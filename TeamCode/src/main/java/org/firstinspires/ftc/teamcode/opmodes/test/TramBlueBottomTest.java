package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

@TeleOp(name = "Tram Blue Bottom Test", group = "Tests")
public class TramBlueBottomTest extends CommandOpMode {
    private Drivetrain drivetrain;
    protected Pose getStartingPose() {
        return new Pose(26.6, 128.66, 315);
    }

    @Override
    public void initialize() {
        this.drivetrain = new Drivetrain(hardwareMap, getStartingPose());
        register(drivetrain);

        schedule(new RunCommand(()->{
            telemetry.addData("x", drivetrain.getPosition().getX());
            telemetry.addData("y", drivetrain.getPosition().getY());
            telemetry.addData("heading", drivetrain.getPosition().getHeadingRadians());

            telemetry.addData("xOffset", 39.75998758682378-drivetrain.getPosition().getX());
            telemetry.addData("yOffset", 104.24001241317622-drivetrain.getPosition().getY());
            telemetry.addData("headingOffset", Math.toRadians(180)-(drivetrain.getPosition().getHeadingRadians()));
            telemetry.update();
        }));

    }
}
