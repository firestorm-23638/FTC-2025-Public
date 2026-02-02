package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "New Intake Test", group = "Tests")
public class NewIntakeTest extends CommandOpMode {

    private CRServo intakeServo;
    private GamepadEx driver;

    @Override
    public void initialize() {
        intakeServo = hardwareMap.get(CRServo.class, "intakeServo");

        driver = new GamepadEx(gamepad1);

        schedule(new RunCommand(() -> {

            if (driver.getButton(GamepadKeys.Button.DPAD_DOWN)) {
                telemetry.addData("power", intakeServo.getPower());
                intakeServo.setPower(intakeServo.getPower() + .05);
            }

            if (driver.getButton(GamepadKeys.Button.DPAD_UP)) {
                telemetry.addData("power", intakeServo.getPower());
                intakeServo.setPower(intakeServo.getPower() + .05);
            }

            telemetry.addData("power", intakeServo.getPower());
            telemetry.update();

        }));
    }
}
