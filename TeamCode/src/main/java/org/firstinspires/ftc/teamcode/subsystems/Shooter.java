package org.firstinspires.ftc.teamcode.subsystems;


import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.command.WaitUntilCommand;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.Debouncer;
import org.firstinspires.ftc.teamcode.util.Util;


public class Shooter extends SubsystemBase {

    private final DcMotorEx leftFlywheelMotor;
    private final DcMotorEx rightFlywheelMotor;
    private final Telemetry telemetry;

    public static final double LOAD_CURRENT = 3;
    private static final double MAX_SPEED = 4100;
    private boolean willReachTargetSpeed = false;
    private static final double ACCEPTABLE_RPM_ERROR = 80;
    private final int TICKS_PER_REVOLUTION = 28;
    private final int SECONDS_PER_MINUTE = 60;
    private final float GEAR_RATIO = 1f;
    private final int IDLE_RPM = 1000;
    private double targetRPM = 0;
    private double currentRPM = 0;
    private double lastRPM = 0;
    private Debouncer debouncer;
    private long lastTime = 0;
    private double maxPower = 1;
    private VoltageSensor voltageSensor;
    private final double kP = 0.0025d;
    private double cachedVelocity = 0;
    public Shooter(HardwareMap hardwareMap, Telemetry telemetry) {
        voltageSensor = hardwareMap.voltageSensor.iterator().next();
        leftFlywheelMotor = hardwareMap.get(DcMotorEx.class, "leftShooter");
        rightFlywheelMotor = hardwareMap.get(DcMotorEx.class, "rightShooter");
        leftFlywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        rightFlywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        this.telemetry = telemetry;
        lastTime = System.nanoTime();
        debouncer = new Debouncer(100, true);
    }
    private double calculateShooterPower() {
        double speedError = this.targetRPM - getSpeed();
        if (targetRPM == 0 || targetRPM == 1000) {
            speedError = 0;
        }
        return Util.clamp(((this.targetRPM / MAX_SPEED) + (speedError * kP)) * (12/voltageSensor.getVoltage()), 0, maxPower);
    }

    @Override
    public void periodic() {
        long now = System.nanoTime();
        double dt = (now - lastTime) / 1e9;
        lastTime = now;

        // Cache velocity read to avoid multiple hardware calls
        cachedVelocity = leftFlywheelMotor.getVelocity();
        currentRPM = cachedVelocity / TICKS_PER_REVOLUTION * GEAR_RATIO * SECONDS_PER_MINUTE;

        if (this.targetRPM - this.currentRPM > 500) {
            setPower(calculateShooterPower());
        } else {
            double power = calculateShooterPower();
//            double current = leftFlywheelMotor.getCurrent(CurrentUnit.AMPS);
//            if (current > LOAD_CURRENT) {
//                power = Math.min(MAX_SPEED, power * 1.1);
//            }
            setPower(power);
        }

        double ROC = (currentRPM - lastRPM) / dt;

        if (currentRPM + (.2 * ROC) + ACCEPTABLE_RPM_ERROR > targetRPM) {
            willReachTargetSpeed = true;
        }

        // Only output loopdt to avoid telemetry overhead
        telemetry.addData("loopDt", dt);
        this.lastRPM = currentRPM;
    }

    public void setPower(double power) {
        leftFlywheelMotor.setPower(power);
        rightFlywheelMotor.setPower(power);
    }

    // ramp up to certain rpm
    public void  setRPM(double targetSpeed) {
        this.targetRPM = targetSpeed;
    }

    public Command shootBall(double targetSpeed) {
        return new RunCommand(() -> setRPM(targetSpeed), this);
    }

    public Command rampUp(double targetSpeed){
        return new InstantCommand(()->setRPM(targetSpeed), this);
    }

    public Command waitUntilFast(double targetSpeed) {

        return new WaitUntilCommand(() -> {
            this.targetRPM = targetSpeed;
            return this.checkSpeed();
        });
    }

    public Command stopShoot() {
        return new InstantCommand(() -> setRPM(0), this);
    }

    public Command setToIdleRPM() {
        return new InstantCommand(() -> setRPM(IDLE_RPM), this);
    }

    // return the current speed (uses cached velocity from periodic())
    public double getSpeed() {
        return currentRPM;
    }

    // check that the current speed is close to the target speed
    public boolean checkSpeed() {
        return debouncer.update(this.targetRPM - this.currentRPM <= ACCEPTABLE_RPM_ERROR);
    }
}
