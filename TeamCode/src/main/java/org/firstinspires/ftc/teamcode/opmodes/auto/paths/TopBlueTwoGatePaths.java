package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import java.util.HashMap;

public class TopBlueTwoGatePaths extends PathBundle {

    double openGateY = 60.0;
    double openGateX = 43.0;

    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
        this.paths = new HashMap<>();

        paths.put("scorePreload", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(29, 129), new Pose(53.000, 94.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(315), Math.toRadians(225))
                .build());

        paths.put("goToFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(53.000, 94.000), new Pose(45, 60.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(225), Math.toRadians(180))
                .build());

        paths.put("pickUpFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(45, 60), new Pose(17.000, 63))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(17, 63),
                                new Pose(60, 64),
                                new Pose(53.000, 94.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(240))
                .build());

        paths.put("openGate", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(53.000, 94.000),
                                new Pose(55.848, 70.697),
                                new Pose(25.000, 59.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(240), Math.toRadians(160))

                .build());

        paths.put("spawnCampGate", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(
                                new Pose(25, 59),

                                new Pose(14, 60)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(160), Math.toRadians(150))
                .build());

        paths.put("scoreSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(14, 60),
                                new Pose(63.831, 66.445),
                                new Pose(53.000, 94.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(105), Math.toRadians(240))
                .build());

        paths.put("openGateSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(53.000, 94.000),
                                new Pose(55.848, 70.697),
                                new Pose(25.000, 59.000)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(240), Math.toRadians(160))

                .build());

        paths.put("spawnCampGateSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(
                                new Pose(25, 59),

                                new Pose(14, 60)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(160), Math.toRadians(150))
                .build());

        paths.put("scoreThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(14, 60),
                                new Pose(63.831, 66.445),
                                new Pose(53.000, 94.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(105), Math.toRadians(240))
                .build());
        paths.put("goToFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(53.000, 94.000), new Pose(45, 81))
                )
                .setLinearHeadingInterpolation(Math.toRadians(240), Math.toRadians(180))
                .build());

        paths.put("pickUpFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(45, 81), new Pose(24.000, 81))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(24, 81), new Pose(58, 108))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(250))
                .build());



    }
}

