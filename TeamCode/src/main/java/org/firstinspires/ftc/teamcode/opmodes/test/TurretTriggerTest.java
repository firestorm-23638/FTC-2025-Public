package org.firstinspires.ftc.teamcode.opmodes.test;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Turret Trigger Test", group = "Tests")
public class TurretTriggerTest extends OpMode {
    private DcMotor turretMotor;
    @Override
    public void init() {
        turretMotor = hardwareMap.get(DcMotor.class, "turretMotor");
    }

    @Override
    public void loop() {
        turretMotor.setPower(gamepad1.left_trigger);
        telemetry.addData("turret", gamepad1.left_trigger);
        telemetry.update();
    }
}
