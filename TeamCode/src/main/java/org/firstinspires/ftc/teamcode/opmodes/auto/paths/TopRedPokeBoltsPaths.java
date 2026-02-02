package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import java.util.HashMap;

public class TopRedPokeBoltsPaths extends PathBundle {

    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
        this.paths = new HashMap<>();


        paths.put("scorePreload", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(119.380, 128.800), new Pose(99.533, 98.933))
                )
                .setLinearHeadingInterpolation(Math.toRadians(225), Math.toRadians(240))
                .build());

        paths.put("goToFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(99.533, 98.933), new Pose(100.653, 59.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(240), Math.toRadians(0))
                .build());

        paths.put("pickUpFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(100.653, 59.000), new Pose(124, 59))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("backUpFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(124, 59.000), new Pose(115, 59))
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                        .build());


        paths.put("openGateFirstPickUp", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(115, 59),
                                new Pose(120, 64))
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))

                .build());


        paths.put("scoreFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                        new Pose(120, 64),
                                        new Pose(84, 64),
                                        new Pose(88, 80))
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("goToBottom", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(88, 80), new Pose(88, 35))
                ).setLinearHeadingInterpolation(Math.toRadians(300), Math.toRadians(0))

                .build());

        paths.put("pickUpBottom", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(88, 35), new Pose(123, 35)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("openGateAfterBottom", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(123, 35),
                                new Pose(111.807, 48.508),
                                new Pose(121, 64)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("scoreBottom", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(121, 64),
                                new Pose(80.2, 66.445),
                                new Pose(88, 80)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("goToTop", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(88, 80), new Pose(98.413, 82.5000))
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))

                .build());

        paths.put("pickUpTop", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(98.413, 82.5000),

                                new Pose(119, 82.5000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))

                .build());

        paths.put("scoreTop", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(119, 82.5000), new Pose(90, 111.427))
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(330))
                .build());


    }

}

