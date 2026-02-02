package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import java.util.HashMap;
public class BottomAutoBluePokeboltsPaths extends PathBundle {
    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
        paths = new HashMap<>();


        paths.put("pickUpHumanPlayerFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(64.779, 9), new Pose(10, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .addPath(
                        new BezierLine(new Pose(10, 9), new Pose(12, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .addPath(
                        new BezierLine(new Pose(12, 9), new Pose(10, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                        .build()
                );


        paths.put("scoreFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(10, 9), new Pose(50, 9))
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
                        new BezierLine(new Pose(50, 9), new Pose(10, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .addPath(
                        new BezierLine(new Pose(10, 9), new Pose(12, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .addPath(
                        new BezierLine(new Pose(12, 9), new Pose(10, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build()
        );

        paths.put("scoreSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(10, 9), new Pose(50, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("waitForGate", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(50, 9), new Pose(9, 43)))
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(90))
                .build());

        paths.put("scoreGate", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(9, 43), new Pose(50, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(180))
                .build());


        paths.put("pickUpHumanPlayerThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(50, 9), new Pose(10, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .addPath(
                        new BezierLine(new Pose(10, 9), new Pose(12, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .addPath(
                        new BezierLine(new Pose(12, 9), new Pose(10, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build()
        );

        paths.put("scoreThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(10, 9), new Pose(50, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());


        paths.put("pickUpHumanPlayerFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(50, 9), new Pose(10, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .addPath(
                        new BezierLine(new Pose(10, 9), new Pose(12, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .addPath(
                        new BezierLine(new Pose(12, 9), new Pose(10, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build()
        );

        paths.put("scoreFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(10, 9), new Pose(50, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());


        paths.put("leave", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(50, 9), new Pose(40, 9))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

    }


}

