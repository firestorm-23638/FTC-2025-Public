package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

import java.util.HashMap;

public class TopBlue9BallPaths extends PathBundle {


    @Override
    public void createPaths(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
        paths = new HashMap<>();


        paths.put("scanObelisk", drivetrain.getPathBuilder()
                .addPath(
                        new BezierLine(new Pose(25.733, 123.2), new Pose(57.7, 94.1))
                )
                .setLinearHeadingInterpolation(Math.toRadians(315), Math.toRadians(50.145))
                .build());
    }


}
