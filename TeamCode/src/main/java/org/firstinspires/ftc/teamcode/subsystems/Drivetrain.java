package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathBuilder;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.util.Config;
import org.firstinspires.ftc.teamcode.util.Position;

//TODO: Snap to angle function
public class Drivetrain extends SubsystemBase {
    public Follower getFollower() {
        return follower;
    }

    private final Follower follower;
    private Position position;
    private static final double kp = 0.035;
    private static Drivetrain drivetrain;
    private static Pose storedPose;
    private Position velocity;
    private long lastTime;
    private double lastHeadingRadians = 0;

    public double getCalculatedAngularVelocity() {
        return calculatedAngularVelocity;
    }

    private double calculatedAngularVelocity;

    public static Drivetrain getInstance(HardwareMap hardwareMap, Pose pose, boolean create) {
        if (drivetrain == null || create) {
            // Always rebuild the follower when requested, but seed it with the last pose we saw
            // so field-oriented drive has an accurate heading after OpMode transitions.
            Pose startingPose = pose != null ? pose : storedPose;
            if (startingPose == null) {
                startingPose = new Pose();
            }
            storedPose = new Pose(startingPose.getX(), startingPose.getY(), startingPose.getHeading());
            drivetrain = new Drivetrain(hardwareMap, startingPose);
        }

        return drivetrain;
    }

    public Drivetrain(HardwareMap hw, Pose pose) {
        follower = Constants.createFollower(hw);
        follower.setStartingPose(pose);
        storedPose = new Pose(pose.getX(), pose.getY(), pose.getHeading());
        position = new Position(pose.getX(), pose.getY(), pose.getHeading());
        velocity = new Position(0, 0, 0);
        lastTime = System.currentTimeMillis();

    }

    @Override
    public void periodic() {
        long currentTime = System.currentTimeMillis();
        double dt = (currentTime - lastTime) / 1000.0;

        if (drivetrain.getPosition() != null) {
            calculatedAngularVelocity = (drivetrain.getPosition().getHeadingRadians() - lastHeadingRadians) / dt;
        } else {
            calculatedAngularVelocity = 0;
        }

        lastTime = currentTime;
        lastHeadingRadians = drivetrain.getPosition().getHeadingRadians();

        follower.update();
        Pose pose = follower.getPose();

        velocity = new Position(follower.getVelocity().getXComponent(), follower.getVelocity().getYComponent(), follower.getAngularVelocity());
        this.position = new Position(pose.getX(), pose.getY(), pose.getHeading());
        storedPose = new Pose(pose.getX(), pose.getY(), pose.getHeading());
    }



    public void updateTeleOpDrive(double x, double y, double rx, boolean fieldCentric) {
        follower.setTeleOpDrive(y,x,rx, !fieldCentric);
    }
    public void startTeleOpDrive(){
        follower.startTeleopDrive();
    }

    //TODO: Finish this
    public void rotateYaw(double radians) {
        this.follower.turn(radians, true);
    }

    public void rotateTo(double radians) {
        this.follower.turnTo(radians);
    }

    public void setMax(double max) {
        this.follower.setMaxPower(max);
    }


    public Position getPosition() {
        return this.position;
    }
    public Position getVelocity() {return this.velocity;}

    public static Pose getStoredPose(Pose defaultPose) {
        if (storedPose == null) {
            return defaultPose;
        }
        return new Pose(storedPose.getX(), storedPose.getY(), storedPose.getHeading());
    }



//    public Pose getPose() {
//        return
//    }

    public void followPath(PathChain path) {
        follower.followPath(path, true);
    }

    public boolean followerIsBusy() {
        return follower.isBusy();
    }

    public PathBuilder getPathBuilder() {
        return new PathBuilder(this.follower);
    }

    public void setPose(Pose pose) {
        this.follower.setPose(pose);
    }
}
