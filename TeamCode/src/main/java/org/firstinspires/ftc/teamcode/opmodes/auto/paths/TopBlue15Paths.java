package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import java.util.HashMap;

public class TopBlue15Paths extends PathBundle {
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
                        new BezierLine(new Pose(45, 60), new Pose(17.000, 60))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(17, 60),
                                new Pose(60, 64),
                                new Pose(53.000, 94.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(240))
                .build());
        //51 inches away from goal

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
                                new Pose(25, 60),

                                new Pose(14, 60)
                        )
                ).setLinearHeadingInterpolation(Math.toRadians(160), Math.toRadians(150))
                .build());

        paths.put("scoreSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(14, 59),
                                new Pose(63.831, 66.445),
                                new Pose(53.000, 94.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(150), Math.toRadians(240))
                .build());

        paths.put("goToThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(53.000, 94.000), new Pose(45, 81))
                )
                .setLinearHeadingInterpolation(Math.toRadians(240), Math.toRadians(180))
                .build());

        paths.put("pickUpThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(45, 81), new Pose(24.000, 81))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(20.000, 81), new Pose(53, 94))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("goToFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(53, 94), new Pose(46, 36.5))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("pickUpFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(46, 36.5), new Pose(17, 36))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(17, 36), new Pose(58, 108))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(250))
                .build());



    }
}
