package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Hood;

@TeleOp(name = "Hood Test", group = "Tests")
public class HoodTest extends CommandOpMode {
    private Drivetrain drivetrain;
    private Hood hood;
    private Aimer aimer;
    private GamepadEx driver;
    private float INCREMENT = 5;

    // from TramBlueBottomTest
    protected Pose getStartingPose() {
        return new Pose(63.663, 9.095, Math.toRadians(90));
    }

    @Override
    public void initialize() {
        this.drivetrain = new Drivetrain(hardwareMap, getStartingPose());
        this.hood = new Hood(hardwareMap, aimer);
        this.driver = new GamepadEx(gamepad1);
        this.aimer = new Aimer(drivetrain, true); // blue alliance

        // max hood position
        driver.getGamepadButton(GamepadKeys.Button.Y).whenPressed(
                hood.extendToMaxCmd()
//                hood.shiftOneGearCmd()
        );

        // min hood position
        driver.getGamepadButton(GamepadKeys.Button.A).whenPressed(
                hood.zeroCmd()
//                hood.shiftBackOneGearCmd()
        );

        // increases hood position
        driver.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(
                new InstantCommand(() -> hood.setPosition(hood.getHoodAngle() + INCREMENT), hood)
        );


        // decreases hood position
        driver.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(
                new InstantCommand(() -> hood.setPosition(hood.getHoodAngle() - INCREMENT), hood)
        );

        register(drivetrain, hood);
        schedule(new RunCommand(()->{
            telemetry.addData("HoodAngle", hood.getHoodAngle());
            telemetry.update();
        }));

    }
}
