package org.firstinspires.ftc.teamcode.opmodes.auto.blue;

import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.opmodes.auto.red.BottomAutoRed18;
import org.firstinspires.ftc.teamcode.opmodes.auto.paths.BottomBlue18Paths;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

@Autonomous
public class BottomAutoBlue18 extends BottomAutoRed18 {

    protected Pose getStartingPose() {
        return new Pose(64.779,9,Math.toRadians(180));
    }

    protected PathBundle createPaths(Drivetrain drivetrain) {
        PathBundle paths = new BottomBlue18Paths();
        paths.createPaths(drivetrain);
        return paths;
    }


}
