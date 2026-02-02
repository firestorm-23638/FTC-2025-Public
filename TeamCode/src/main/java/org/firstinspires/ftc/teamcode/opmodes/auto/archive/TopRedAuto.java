package org.firstinspires.ftc.teamcode.opmodes.auto.archive;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

public class TopRedAuto extends TopBlueAuto {

    private double makeXRed(double x) {
        return 144 - x;
    }

    private double makeAngRed(double x) {
        return 180 - x;
    }
    @Override
    protected Pose getStartingPose() {
        return new Pose(115.109402086, 135.240909836, Math.toRadians(225));
    }

    public double getTargetSpeed(){
        return 1570;
    }

    @Override
    protected void buildPaths(Drivetrain drivetrain) {
        /* build paths here */
        int shootAng = 132;
        int pickUpAng = 180;
        double shootX = 92;
        double shootY = 94.;

        scanObelisk = drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose( makeXRed(25.733), 123.2), new Pose(96.58, 114))
                )
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(315)), Math.toRadians(makeAngRed(50.145)))
                .build();

        scorePreload = drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(96.58, 114), new Pose(shootX, shootY))
                )
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(50.145)), Math.toRadians(makeAngRed(shootAng)))
                .build();
//                .addPath(
//                        new BezierLine(new Pose(56.12084592145015, 135.51661631419938), new Pose(58.949, 82.224))
//                )
//                .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(90))
//                .build();

        goToFirst = drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(shootX, shootY), new Pose(makeXRed(48), 83.86)))
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(133)), Math.toRadians(makeAngRed(pickUpAng)))
                .build();

        pickUpFirst = drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(makeXRed(48), 83.86), new Pose(makeXRed(19), 83.86)))
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(pickUpAng)), Math.toRadians(makeAngRed(pickUpAng)))
                .build();

        scoreFirst = drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(makeXRed(19), 83.86), new Pose(shootX, shootY)))
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(pickUpAng)), Math.toRadians(makeAngRed(shootAng+6)))
                .build();

        goToSecond = drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(shootX, shootY), new Pose(makeXRed(45.8), 60)))
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(shootAng+6)), (Math.toRadians(makeAngRed(pickUpAng))))
                .setBrakingStrength(0.5)
                .setBrakingStart(2)
                .build();

        pickUpSecond = drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(makeXRed(45.8), 58), new Pose(makeXRed(19), 58)))
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(pickUpAng)), Math.toRadians(makeAngRed(pickUpAng)))
                .build();

        scoreSecond = drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(makeXRed(19), 60), new Pose(shootX, shootY)))
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(pickUpAng)), Math.toRadians(makeAngRed(shootAng+6)))
                .build();

        goToThird = drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(shootX, shootY), new Pose(makeXRed(45.8), 37)))
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(shootAng+6)), Math.toRadians(makeAngRed(pickUpAng)))
                .build();

        pickUpThird = drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(makeXRed(45.8), 37), new Pose(makeXRed(12), 37)))
                .setLinearHeadingInterpolation(Math.toRadians(makeAngRed(pickUpAng)), Math.toRadians(makeAngRed(pickUpAng)))
                .build();


    }
}
