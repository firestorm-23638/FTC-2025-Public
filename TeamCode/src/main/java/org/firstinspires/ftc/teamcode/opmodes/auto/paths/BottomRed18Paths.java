package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import java.util.HashMap;

public class BottomRed18Paths extends PathBundle {

    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.paths = new HashMap<>();
        this.drivetrain = drivetrain;
        paths.put("pickUpFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(79.300, 9.000), new Pose(130.400, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("scoreFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(130.400, 9.000), new Pose(82.300, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("pickUpSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(82.300, 9.000),
                                new Pose(77.310, 66.690),
                                new Pose(135.929, 62.442)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("scoreSecond", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(135.929, 62.442), new Pose(84.000, 84.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("pickUpThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(84.000, 84.000), new Pose(131.000, 84.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("scoreThird", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(131.000, 84.000), new Pose(84.000, 84.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("pickUpFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(84.000, 84.000),
                                new Pose(76.248, 27.398),
                                new Pose(134.230, 35.044)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("scoreFourth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(134.230, 35.044), new Pose(82.300, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("pickUpFifth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(82.300, 9.000), new Pose(130.400, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("scoreFifth", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(130.400, 9.000), new Pose(82.300, 9.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());

        paths.put("leave", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(82.300, 9.000), new Pose(110.000, 70.000))
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build());
    }



}
