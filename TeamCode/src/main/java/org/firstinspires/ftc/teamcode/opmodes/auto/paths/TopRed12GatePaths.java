package org.firstinspires.ftc.teamcode.opmodes.auto.paths;


import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import java.util.HashMap;

public class TopRed12GatePaths extends PathBundle {
    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
        this.paths = new HashMap<>();

        paths.put("scorePreload", drivetrain.getPathBuilder()
                .addPath(
                    new BezierLine(new Pose(119.380, 128.800), new Pose(96.613, 102.880))
                )
                .setLinearHeadingInterpolation(Math.toRadians(225), Math.toRadians(300))
                .build());


        paths.put("goToFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(96.613, 102.880), new Pose(99.000, 58.000))
                ).setLinearHeadingInterpolation(Math.toRadians(300), Math.toRadians(0))
                .build());

        paths.put("pickUpFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(
                                new Pose(99.000, 58.000), new Pose(126.000, 58.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("openGate", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(126.000, 58.000),
                                new Pose(122.920, 65.793),
                                new Pose(128.000, 69.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("scoreFirst", drivetrain.getPathBuilder()
                .addPath(
        new BezierCurve(
                new Pose(128.000, 69.000),
                new Pose(97.833, 59.480),
                new Pose(92.500, 94.000)
            )
        ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(310))
                .build());

        paths.put("goToSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(
                                new Pose(92.500, 94.000),

                                new Pose(100.000, 84.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(310), Math.toRadians(0))
                .build());

        paths.put("pickUpSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(100.000, 84.000), new Pose(127.000, 84.000)))
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("scoreSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(127.000, 84.000), new Pose(92.500, 94.000)))
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(330))
                .build());

        paths.put("goToThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(
                                new Pose(92.500, 94.000), new Pose(100.000, 35.000)))
                .setLinearHeadingInterpolation(Math.toRadians(330), Math.toRadians(0))
                .build());

        paths.put("pickUpThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(
                        new Pose(100.000, 35.000), new Pose(135.400, 35.000))
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("scoreThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(135.400, 35.000),
                                new Pose(90.000, 57.047),
                                new Pose(91.000, 116.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(270))
                .build());

    }
}
