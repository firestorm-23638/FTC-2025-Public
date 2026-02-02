package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.util.Config;

@TeleOp(name = "Red TeleOp", group = "TeleOp")
public class RedTeleOp extends BlueTeleOp{
    @Override
    public void setSide(){
        Config.isRedAlliance = true;
    }

    @Override
    public Pose startPose(){
        return new Pose(119.38, 128.8, Math.toRadians(225));
    }


}
