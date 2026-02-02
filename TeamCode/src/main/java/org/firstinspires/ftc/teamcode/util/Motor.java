package org.firstinspires.ftc.teamcode.util;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.util.detectors.JamChecker;

import java.util.function.DoubleSupplier;

public class Motor {
    private int currentTick;
    private int targetTick;
    private final DcMotorEx motor;
    public final float encoderResolution;
    public final double kP;
    public final double kD;

    private long lastTime = 0;
    private double lastError = 0;
    private double errors = 0;
    private final JamChecker jamChecker;
    private final Debouncer debouncer;
    private final boolean positiveEncoderDirection;
    private final float frictionOvercomeCoefficient;
    private final double speedFactor;
    private final Double compensationAmount;
    private double power = 0;

    private final DoubleSupplier compensationSupplier;

    /**
     *
     * @param motor DcMotorEx
     * @param encoderResolution The encoder resolution of the motor
     * @param kP PID
     * @param kD PID
     * @param frictionOvercomeCoefficient A small value influencing the power of the motor, it is multiplied by Math.signum and helps overcome friction
     * @param speedFactor Multiplied onto the overall power of the motor to reduce its overall speed
     * @param positiveEncoderDirection The direction of the motor
     */
    public Motor(DcMotorEx motor, float encoderResolution, double kP, double kD, float frictionOvercomeCoefficient, double speedFactor, Double compensationAmount, boolean positiveEncoderDirection,
                 DoubleSupplier compensationSupplier) {
        this.motor = motor;
        this.encoderResolution = encoderResolution;
        this.kP = kP;
        this.kD = kD;
        this.positiveEncoderDirection = positiveEncoderDirection;
        this.frictionOvercomeCoefficient = frictionOvercomeCoefficient;
        this.speedFactor = speedFactor;
        this.compensationAmount = compensationAmount;
        lastTime = System.nanoTime();
        jamChecker = new JamChecker(motor, 3, 0.1f);;
        debouncer = new Debouncer(500, true);
        this.compensationSupplier = compensationSupplier;
    }

    // Returns true if the motor is busy
    public boolean isBusy() {
        return motor.isBusy();
    }

    // Rotates toward the target position
    public long rotate() {
        long now = System.nanoTime();
        long dt = (long) ((now - lastTime) / 1e9);
        lastTime = now;

        currentTick = this.positiveEncoderDirection ? motor.getCurrentPosition() : -motor.getCurrentPosition();
        double err =  currentTick - targetTick;
        double velError = -this.getVelocity() - 0;
        double compAmount = compensationSupplier.getAsDouble();
        double res = -(kP * err) - (kD * velError);
        power = res + Math.signum(res)*frictionOvercomeCoefficient * speedFactor + Math.signum(res)*Math.abs(compAmount);
        motor.setPower(power);
        return dt;
    }

    public void clearErrors() {
        errors = 0;
    }

    public void setTargetPosition(int targetTick){
        this.targetTick = targetTick;
    }

    public void rotateToAngle(double angle, double ratio, boolean absolute) {
        int calculatedTick = (int) ((angle / 360) * encoderResolution * 1/ratio);
        if (absolute) {
            rotateToTick(calculatedTick);
        } else {
            double relativeTick = motor.getCurrentPosition() % encoderResolution;
            rotateToTick((int) (relativeTick + calculatedTick));
        }
    }
    public void rotateToTick(int tick) {
        targetTick = tick;
    }

    public void reset() {
        targetTick = 0;
        currentTick = 0;
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public boolean checkJam(){
        return debouncer.update(jamChecker.isJammed());
    }

    /**
     *
     * @return int (the number of revolutions the motor has made)
     */
    public int getRevolutions() {
        return (int) (-motor.getCurrentPosition() / encoderResolution);
    }

    /**
     * Returns the angle that the turret motor is currently facing
     * @return double Angle
     */
    public double getCurrentAngle() {
        return (this.currentTick / encoderResolution);
    }
    public int getCurrentTick(){
        return this.currentTick;
    }
    public int getTargetTick(){
        return  this.targetTick;
    }

    public double getVelocity() {
        return motor.getVelocity();
    }

    public void setPower(){

    }

    public double getPower() {
        return power; 
    }
}