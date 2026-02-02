package org.firstinspires.ftc.teamcode.opmodes.teleop.archive;

import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.teamcode.util.Config;

public class RobotCentricRed extends RobotCentricBlue {
    @Override
    public void setSide() {
        Config.isRedAlliance = true;
    }

    private double makeXRed(double x) {
        return 144 - x;
    }

    private double makeAngRed(double x) {
        return 180 - x;
    }
    @Override
    public Pose startPose(){
        return new Pose(115.109402086, 135.240909836, Math.toRadians(225));

    }
}
