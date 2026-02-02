package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import java.util.concurrent.atomic.AtomicBoolean;

@TeleOp(name = "Tram Blue Side Test", group = "Tests")
public class TramBlueSideTest extends CommandOpMode {
    private Drivetrain drivetrain;
    protected Pose getStartingPose() {
        return new Pose(29, 129, Math.toRadians(315));
    }
    private Shooter shooter;
    private double currentRPM;
    private Aimer aimer;

    @Override
    public void initialize() {
        this.drivetrain = new Drivetrain(hardwareMap, getStartingPose());
        register(drivetrain);

        AtomicBoolean lastDpadDown = new AtomicBoolean(false);
        AtomicBoolean lastDpadUp = new AtomicBoolean(false);

        schedule(new RunCommand(()->{


            telemetry.addData("x", drivetrain.getPosition().getX());
            telemetry.addData("y", drivetrain.getPosition().getY());
            telemetry.addData("heading", drivetrain.getPosition().getHeadingRadians());

            telemetry.addData("xOffset", 7.655913978494624-drivetrain.getPosition().getX());
            telemetry.addData("yOffset", 9.032258064516123-drivetrain.getPosition().getY());
            telemetry.addData("headingOffset", Math.toRadians(0)-(drivetrain.getPosition().getHeadingRadians()));

//            telemetry.addData("distance", aimer.getDistanceFromGoal());
            telemetry.update();
        }));

    }






}
