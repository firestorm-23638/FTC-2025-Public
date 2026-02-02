package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import java.util.HashMap;

public class TopRed15Paths extends PathBundle {

    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
        this.paths = new HashMap<>();


        paths.put("scorePreload", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(new Pose(119.380, 128.800), new Pose(99.533, 98.933))
            )
            .setLinearHeadingInterpolation(Math.toRadians(225), Math.toRadians(315))
            .build());

        paths.put("goToFirst", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(new Pose(99.533, 98.933), new Pose(96, 57.000))
            )
            .setLinearHeadingInterpolation(Math.toRadians(45), Math.toRadians(0))
            .build());

        paths.put("pickUpFirst", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(new Pose(96, 57.000), new Pose(123, 57.000))
            )
            .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
            .build());

        paths.put("scoreFirst", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(new Pose(123, 57.000), new Pose(100.000, 59))
            ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(300))

            .addPath(new BezierLine(new Pose(100, 59), new Pose(91, 83)))
            .setLinearHeadingInterpolation(Math.toRadians(300), Math.toRadians(0))
            .build());

        paths.put("openGate", drivetrain.getPathBuilder()
            .addPath(
                new BezierCurve(
                        new Pose(91, 83),
                        new Pose(89.687, 43.727),
                        new Pose(119, 60))
            ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
            .build());

        paths.put("spawnCampGate", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(new Pose(119, 60), new Pose(128.5, 54))
            ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(50))
//                .addPath(
//                        new BezierLine(new Pose(127.7, 54), new Pose(127.7, 55))
//                ).setLinearHeadingInterpolation(Math.toRadians(50), Math.toRadians(90))

            .build());

        paths.put("scoreSecond", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(
                    new Pose(128.5, 54), new Pose(114.5, 54))
            ).setLinearHeadingInterpolation(Math.toRadians(50), Math.toRadians(0))
            .addPath(
                new BezierLine(
                    new Pose(114.5, 57.000), new Pose(91, 83)
                )
            ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(300))

            .build());

        paths.put("goToThird", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(new Pose(91, 83), new Pose(98.413, 82.5000))
            ).setLinearHeadingInterpolation(Math.toRadians(300), Math.toRadians(0))

            .build());

        paths.put("pickUpThird", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(new Pose(98.413, 82.5000),

                    new Pose(120, 82.5000)
                )
            ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))

            .build());

        paths.put("scoreThird", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(new Pose(120, 82.5000),
                        new Pose(91, 83)
                )
            ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(270))

            .build());

        paths.put("goToFourth", drivetrain.getPathBuilder()
        .addPath(
                new BezierCurve(
                        new Pose(114.460, 122.340),
                        new Pose(83.964, 68.746),
                        new Pose(79.493, 35.218),
                        new Pose(91, 83)
                )
        ).setTangentHeadingInterpolation()

                .build());

        paths.put("goToFourthOld", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(
                    new Pose(91, 83),

                    new Pose(99.493, 35.000)
                )
            ).setLinearHeadingInterpolation(Math.toRadians(270), Math.toRadians(0))
            .build());

        paths.put("pickUpFourth", drivetrain.getPathBuilder()
            .addPath(
                new BezierLine(new Pose(99.493, 35.000),

                    new Pose(125, 35.000)
                )
            ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))

            .build());

        paths.put("scoreFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(125, 35),
                                new Pose(83.585, 82.245),
                                new Pose(90, 111.427)
                        )
                ).setTangentHeadingInterpolation()
                .setReversed()
                .build());

//        paths.put("scoreFourth", drivetrain.getPathBuilder()
//            .addPath(
//                new BezierCurve(
//                        new Pose(128, 35.000),
//                        new Pose(98.3, 56.1),
//                        new Pose(100, 111.427)
//                )
//            ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(270))
//            .build());


    }

}
