package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DigitalChannel;

@TeleOp(name = "Beam Break Test", group = "Tests")
public class BeamBreakTest extends OpMode {
    private DigitalChannel beamBreak;
    @Override
    public void init() {

        beamBreak = hardwareMap.digitalChannel.get("beamBreak");

    }

    @Override
    public void loop() {
        telemetry.addData("beam broken", beamBreak.getState());
        telemetry.update();
    }
}
