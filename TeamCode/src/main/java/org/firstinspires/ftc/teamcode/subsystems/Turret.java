package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.Motor;
import org.firstinspires.ftc.teamcode.util.Vect2;

//TODO: Update turret domain so wiring is not messed up
public class Turret extends SubsystemBase {
    private HardwareMap hardwareMap;
    private Drivetrain drivetrain;
    private Motor turretMotor;
//    private LimitSwitch limitSwitch;
    private Telemetry telemetry;
    private Aimer aimer;
    //    private Limelight limelight;
    private static final int EPS = 30;
    private static final double MAX_ANGLE = 180;
    public final static float encoderResolution = 825f;
    // if 45 degrees away, rotate at max speed
    public final static double kP = 1d/45;
    // the faster the turret is moving, the higher kD will dampen it so it will not overshoot the target
    public final static double kD = -0.000014 * 40;
    public double currentRotDeg = 0;
    private static final double GEAR_RATIO = 1d;//(double) 24 / 136;
    private Double compensationAmount = 0d;
    private final double DAMPING_FACTOR = 0.07d;

    public Turret(HardwareMap hardwareMap, Drivetrain drivetrain, Aimer aimer, Telemetry telemetry) {
        DcMotorEx motor = hardwareMap.get(DcMotorEx.class, "turretMotor");
        motor.setDirection(DcMotorSimple.Direction.REVERSE);

        this.turretMotor = new Motor(motor,
                encoderResolution,
                kP,
                kD,
                0.015f,
                1,
                compensationAmount,
                true,
                () -> 0
        );
//        this.limitSwitch = limitSwitch;
        this.telemetry = telemetry;
        this.drivetrain = drivetrain;
        this.aimer = aimer; // assuming goal is blue (for now)
    }

    @Override
    public void periodic() {
        turretMotor.rotate();
//        limitSwitch.isZero();
    }

    /**
     * Sets the angle absolutely using the origin as a point of reference (only angles from 0-360)
     * ex. currentAngle = 60, rotating 40 would rotate backwards 20 degrees instead of rotating to 100)
     * @param angle Absolute angle to rotate to
     */
    public void setAngle(double angle) {
        // hard clamp
        angle = convertToNormal(angle);

        currentRotDeg = angle;

        // NOTE: Cannot us assertions because they will cause a kernel panic that will kill the robot
        //assert(angle >= 0 && angle <= 360);
        if (angle <= MAX_ANGLE) {
            turretMotor.rotateToAngle(angle, GEAR_RATIO,true);
        } else {
            turretMotor.rotateToAngle(angle - 360, GEAR_RATIO, true);
        }
    }

    public Command setAngleCmd(double angle){
        return new InstantCommand(() -> setAngle(angle), this);
    }

    /**
     * Makes the turret face the goal
     */
    public void faceGoal() {
        /*
        getRobotYaw() tells us how much the robot needs to turn relative to it's current direction
        adding it to the turret's current rotation makes it an absolute angle which is what setAngle() requires
         */
        double absoluteTurn = aimer.getTurretYawToGoal(false); // may have to adjust offset
        setAngle(absoluteTurn);
    }

    public void facePoint(Vect2 point) {
        double absoluteTurn = aimer.getTurretYawToPoint(point,false); // may have to adjust offset
        setAngle(absoluteTurn);
    }

    private long lastSecond = 0;

    public void rezero() {
//        long lastTime = System.currentTimeMillis();
//        long now = lastTime;  // convert ms → seconds
//
//        telemetry.addData("lastTime", lastTime);
//        telemetry.addData("now", now);
//
//        final int STARTING_ANGLE = 10;
//
//        turretMotor.rotateToAngle(STARTING_ANGLE, GEAR_RATIO, true);
//
//        for (int i = 0; i < 20; i++) {
//            while (now <= lastTime + 500) {
//                now = System.currentTimeMillis();
//            }

//            if (limitSwitch.isZero())  {
//                turretMotor.reset();
//                break;
//            }

//            turretMotor.rotateToAngle(STARTING_ANGLE - i, GEAR_RATIO, true);
//            lastTime = now;
//        }
    }

    /**
     * Converts angles into the acceptable range 0-360 degrees (if outside of this range)
     * @param inputAngle The angle (in degrees) to normalize
     * @return Normalized angle
     */
    private double convertToNormal(double inputAngle){
        inputAngle %= 360;

        if (inputAngle < 0) {
            // if the angle is negative, adding 360 wraps back onto the circle without changing direction
            inputAngle = (360 + inputAngle);
        }

        return inputAngle;
    }

    public static double ConvertToNormal(double inputAngle) {
        inputAngle %= 360;

        if (inputAngle < 0) {
            // if the angle is negative, adding 360 wraps back onto the circle without changing direction
            inputAngle = (360 + inputAngle);
        }

        return inputAngle;
    }

    public double getTurretPower() {
        return turretMotor.getPower();
    }

    public int getCurrentTick() {
        return turretMotor.getCurrentTick();
    }

}
