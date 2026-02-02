package org.firstinspires.ftc.teamcode.opmodes.auto.blue;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.opmodes.auto.paths.TopBluePokeboltsPaths;
import org.firstinspires.ftc.teamcode.opmodes.auto.red.TopAutoRed15;
import org.firstinspires.ftc.teamcode.opmodes.auto.paths.TopBlue15Paths;
import org.firstinspires.ftc.teamcode.opmodes.auto.red.TopAutoRedPokebolts;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.PathBundle;

@Autonomous
public class TopAutoBluePokebolts extends TopAutoRedPokebolts {

    @Override
    protected Pose getStartingPose(){
        return new Pose(29, 129, Math.toRadians(315));
    }

    protected boolean isBlue() {
        return true;
    }

    protected PathBundle createPaths(Drivetrain drivetrain){
        PathBundle paths = new TopBluePokeboltsPaths();
        paths.createPaths(drivetrain);
        return paths;
    }

    protected double getInitialTurretAngle() {
        return 91.5562711540138;
    }

    @Override
    protected Command prepForFirstShoot() {
        return new SequentialCommandGroup(
                shooter.rampUp(1925),
                indexerV2.prepareToShootCmd(true),
                indexerV2.nearTarget().withTimeout(1000),
                kicker.pushBall(),
                kicker.pushBall()
        );
    }
    @Override
    protected Command prepForShoot() {
        return new SequentialCommandGroup(
                shooter.rampUp(1950),
                indexerV2.prepareToShootCmd(true),
                indexerV2.nearTarget().withTimeout(1000),
                kicker.pushBall(),
                kicker.pushBall()
        );
    }

    @Override
    protected Command prepForLastShoot() {
        return new SequentialCommandGroup(
                shooter.rampUp(1900),
                indexerV2.prepareToShootCmd(true),
                indexerV2.nearTarget().withTimeout(1000),
                kicker.pushBall(),
                kicker.pushBall()
        );
    }

}