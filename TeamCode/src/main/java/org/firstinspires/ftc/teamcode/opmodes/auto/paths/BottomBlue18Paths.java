package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import java.util.HashMap;
public class BottomBlue18Paths extends PathBundle {
    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
        paths = new HashMap<>();


        paths.put("goToFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(64.779, 9), new Pose(64.779, 36))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("pickUpFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(64.779, 36), new Pose(17, 36))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(17, 36), new Pose(50, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

//        paths.put("openGate", drivetrain.getPathBuilder()
//                .addPath(new BezierLine(new Pose(19, 58.5), new Pose(28, 58.5)))
//                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
//
//                .addPath(new BezierLine(new Pose(28, 58.5), new Pose(22, 63)))
//                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
//                .build()
//        );


        paths.put("goToSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(50, 9), new Pose(50, 62))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("pickUpSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(50, 62), new Pose(17.000, 64.5))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(17, 64.5), new Pose(50, 12)))
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("pickUpFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(50, 12 ), new Pose(9.5, 10))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());


        paths.put("scoreFourth", drivetrain.getPathBuilder()
                        .addPath(new BezierLine(new Pose(9.5, 10), new Pose(50, 12)))
                        .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                        .build());

        paths.put("pickUpFifth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(50, 12 ), new Pose(9.5, 10))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());


        paths.put("scoreFifth", drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(9.5, 10), new Pose(50, 12)))
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());


        paths.put("leave", drivetrain.getPathBuilder()
                .addPath(new BezierLine(new Pose(50, 12), new Pose(32, 12)))
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

    }


}
