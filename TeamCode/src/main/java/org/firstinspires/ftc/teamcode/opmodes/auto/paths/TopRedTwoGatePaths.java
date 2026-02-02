package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import java.util.HashMap;

public class TopRedTwoGatePaths extends PathBundle {

    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
        this.paths = new HashMap<>();


        paths.put("scorePreload", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(119.380, 128.800), new Pose(99.533, 98.933))
                )
                .setLinearHeadingInterpolation(Math.toRadians(225), Math.toRadians(225))
                .build());

        paths.put("goToFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(99.533, 98.933), new Pose(100.653, 59.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(225), Math.toRadians(0))
                .build());

        paths.put("pickUpFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(100.653, 59.000), new Pose(128.000, 52))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(12))
                .build());

        paths.put("scoreFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(128.000, 62.000), new Pose(100.000, 59))
                ).setLinearHeadingInterpolation(Math.toRadians(12), Math.toRadians(300))

                .addPath(new BezierLine(new Pose(100, 59), new Pose(88, 80)))
                .setLinearHeadingInterpolation(Math.toRadians(300), Math.toRadians(300))
                .build());

        paths.put("openGate", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(88, 80),
                                new Pose(89.687, 43.727),
                                new Pose(128.000, 58.880))
                ).setLinearHeadingInterpolation(Math.toRadians(300), Math.toRadians(35))

                .build());

        paths.put("spawnCampGate", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(128, 58.880), new Pose(130.000, 56.000))
                ).setLinearHeadingInterpolation(Math.toRadians(35), Math.toRadians(60))

                .build());

        paths.put("scoreSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(
                                new Pose(130.000, 57.000), new Pose(115, 57))
                ).setLinearHeadingInterpolation(Math.toRadians(60), Math.toRadians(0))

                .addPath(
                        new BezierLine(
                                new Pose(115, 57.000), new Pose(88, 80)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(300))

                .build());

        paths.put("openGateSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(88, 80),
                                new Pose(89.687, 43.727),
                                new Pose(128.000, 58.880))
                ).setLinearHeadingInterpolation(Math.toRadians(300), Math.toRadians(35))

                .build());

        paths.put("spawnCampGateSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(128, 58.880), new Pose(130.000, 56.000))
                ).setLinearHeadingInterpolation(Math.toRadians(35), Math.toRadians(60))

                .build());

        paths.put("scoreThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(
                                new Pose(130.000, 57.000), new Pose(115, 57))
                ).setLinearHeadingInterpolation(Math.toRadians(60), Math.toRadians(0))

                .addPath(
                        new BezierLine(
                                new Pose(115, 57.000), new Pose(88, 80)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(300))

                .build());

        paths.put("goToFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(88, 80), new Pose(98.413, 82.5000))
                ).setLinearHeadingInterpolation(Math.toRadians(300), Math.toRadians(0))

                .build());

        paths.put("pickUpFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(98.413, 82.5000),

                                new Pose(123.5000, 82.5000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))

                .build());

        paths.put("scoreFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(123.5000, 82.5000),

                                new Pose(82.5000, 111.427)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(330))

                .build());


    }

}
