package org.firstinspires.ftc.teamcode.opmodes.test;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Indexer Kicker Test", group = "Tests")
public class  IndexerKickerTest extends OpMode {
    private DcMotorEx indexerMotor;
    private Servo kicker;
    private boolean lastXState = false;

    @Override
    public void init() {
        indexerMotor = hardwareMap.get(DcMotorEx.class, "indexerMotor");
        kicker = hardwareMap.get(Servo.class, "kicker");
    }

    @Override
    public void loop() {
        telemetry.addData("Indexer Position", indexerMotor.getCurrentPosition());

        if (gamepad1.a) {
            kicker.setPosition(0.12);
        } else {
            kicker.setPosition(0.01);
        }


        if (gamepad1.x && !lastXState) {
            indexerMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            indexerMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
        lastXState = gamepad1.x;
        telemetry.update();
    }
}
