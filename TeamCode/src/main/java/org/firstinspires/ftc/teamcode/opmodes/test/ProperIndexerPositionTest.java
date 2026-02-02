package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.subsystems.Indexer;
import org.firstinspires.ftc.teamcode.subsystems.IndexerV2;
import org.firstinspires.ftc.teamcode.subsystems.Intake;

@TeleOp(name = "Proper Indexer Position Test", group = "Tests")
public class ProperIndexerPositionTest extends CommandOpMode {
    public GamepadEx driver;
    public IndexerV2 indexer;
    private Intake intake;
    @Override
    public void initialize() {
        this.driver = new GamepadEx(gamepad1);
        this.intake = new Intake(hardwareMap, telemetry);
        this.indexer = new IndexerV2(hardwareMap, intake, telemetry);

        register(indexer);
        schedule(new RunCommand(telemetry :: update));
        schedule(new RunCommand(()->{
            telemetry.addData("indexerPos", indexer.getCurrentPosition());
        }
        ));

        // ball started being pushed up at position 21

        /*
        if we dont care about order shift 21 degrees, if we do rotate 240 + 21
         */
    }

}
