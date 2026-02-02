package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import java.util.HashMap;

public class TopBluePokeboltsPaths extends PathBundle {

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
                        new BezierLine(new Pose(45, 60), new Pose(20, 60))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("backUpFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(20, 60), new Pose(30, 60))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("openGateFirstPickUp", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(30, 60), new Pose(27, 64))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreFirst", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(27, 64),
                                new Pose(60, 64),
                                new Pose(53.000, 94.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(240))
                .build());

        paths.put("goToBottom", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(53, 94), new Pose(46, 36.5))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("pickUpBottom", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(46, 36.5), new Pose(17, 36))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("openGateAfterBottom", drivetrain.getPathBuilder()
                .addPath(
        new BezierCurve(
                new Pose(17.000, 36.000),
                new Pose(31.138, 50.769),
                new Pose(20, 68.000)
        )
        ).setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreBottom", drivetrain.getPathBuilder()
                .addPath(
                        new BezierCurve(
                                new Pose(20, 68),
                                new Pose(63.831, 66.445),
                                new Pose(53.000, 94.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(240))
                .build());

        paths.put("goToTop", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(53.000, 94.000), new Pose(45, 81))
                )
                .setLinearHeadingInterpolation(Math.toRadians(240), Math.toRadians(180))
                .build());

        paths.put("pickUpTop", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(45, 81), new Pose(24.000, 81))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                .build());

        paths.put("scoreTop", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(24, 81), new Pose(58, 108))
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(250))
                .build());



    }
}


