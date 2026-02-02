package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.button.Trigger;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.IndexerV2;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.util.Config;
import org.firstinspires.ftc.teamcode.util.Patterns;

@TeleOp(group = "Tests", name = "Ideal Indexer Position Test")
public class IdealIndexerPosTest extends CommandOpMode {
    private Intake intake;
    private IndexerV2 indexerV2;
    private GamepadEx driver;

    public void setGPP() {
        Config.CURRENT_PATTERN = Patterns.GPP;
    }

    public void setPGP() {
        Config.CURRENT_PATTERN = Patterns.PGP;
    }

    public void setPPG() {
        Config.CURRENT_PATTERN = Patterns.PPG;
    }

    @Override
    public void initialize() {
        intake = new Intake(hardwareMap, telemetry);
        indexerV2 = new IndexerV2(hardwareMap, intake, telemetry);


        driver = new GamepadEx(gamepad1);
        schedule(new RunCommand(telemetry::update));

        driver.getGamepadButton(GamepadKeys.Button.A)
            .whenPressed(indexerV2.goToSlotCmd(2));

        driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whenPressed(intake.intakeBall())
                    .whenReleased(intake.stop());

        driver.getGamepadButton(GamepadKeys.Button.B)
            .whenPressed(indexerV2.setSlotColorsCmd("GPP").andThen(new InstantCommand(this::setGPP), indexerV2.goToBestStartingLocationCmd()));

        driver.getGamepadButton(GamepadKeys.Button.X)
            .whenPressed(indexerV2.setSlotColorsCmd("GPP").andThen(new InstantCommand(this::setPGP), indexerV2.goToBestStartingLocationCmd()));

        driver.getGamepadButton(GamepadKeys.Button.Y)
            .whenPressed(indexerV2.setSlotColorsCmd("GPP").andThen(new InstantCommand(this::setPPG), indexerV2.goToBestStartingLocationCmd()));

        driver.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
            .whenPressed(indexerV2.goToSlotCmd(0));

        new Trigger(intake::isBeamBroken).and(driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)).and(new Trigger(() -> !indexerV2.isFull()))
            .whenActive(indexerV2.setCurrentSlotColorCmd().andThen(indexerV2.rotate120Cmd(false)));

        register(indexerV2, intake);

        schedule(new RunCommand(() -> {
            telemetry.addData("currentSlot", indexerV2.getIntakeIndex());
        }));
    }
}
