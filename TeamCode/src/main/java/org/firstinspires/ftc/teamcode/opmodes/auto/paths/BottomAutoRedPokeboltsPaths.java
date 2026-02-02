package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import java.util.HashMap;
public class BottomAutoRedPokeboltsPaths extends PathBundle {
    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
        paths = new HashMap<>();


        paths.put("pickUpHumanPlayerFirst", drivetrain.getPathBuilder()
                        .addPath(
                                new BezierLine(new Pose(79.300, 9.000), new Pose(134, 9.000))
                        )
                        .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                        .addPath(
                                new BezierLine(new Pose(134, 9.000), new Pose(132, 9.000))
                        )
                        .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                        .addPath(
                                new BezierLine(new Pose(132, 9.000), new Pose(134, 9.000))
                        )
                        .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                        .addPath(
                                new BezierLine(new Pose(134, 9.000), new Pose(132, 9.000))
                        )
                        .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                        .build());


                    paths.put("scoreFirst", drivetrain.getPathBuilder()
                            .addPath(
                                    new BezierLine(new Pose(132, 9), new Pose(79.3, 9))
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


        paths.put("pickUpHumanPlayerSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(79.300, 9.000), new Pose(134, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .addPath(
                        new BezierLine(new Pose(134, 9.000), new Pose(132, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .addPath(
                        new BezierLine(new Pose(132, 9.000), new Pose(134, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .addPath(
                        new BezierLine(new Pose(134, 9.000), new Pose(132, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());


        paths.put("scoreSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(132, 9), new Pose(79.3, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("waitForGate", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(79.3, 9), new Pose(135, 43)))
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(90))
                .build());

        paths.put("scoreGate", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(135, 43), new Pose(79.3, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(180))
                .build());


        paths.put("pickUpHumanPlayerThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(79.300, 9.000), new Pose(134, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .addPath(
                        new BezierLine(new Pose(134, 9.000), new Pose(132, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .addPath(
                        new BezierLine(new Pose(132, 9.000), new Pose(134, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .addPath(
                        new BezierLine(new Pose(134, 9.000), new Pose(132, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());


        paths.put("scoreThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(132, 9), new Pose(79.3, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());


        paths.put("pickUpHumanPlayerFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(79.300, 9.000), new Pose(134, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .addPath(
                        new BezierLine(new Pose(134, 9.000), new Pose(132, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .addPath(
                        new BezierLine(new Pose(132, 9.000), new Pose(134, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .addPath(
                        new BezierLine(new Pose(134, 9.000), new Pose(132, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());


        paths.put("scoreFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(132, 9), new Pose(79.3, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());


        paths.put("leave", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(79.3, 9), new Pose(90, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

    }


}


