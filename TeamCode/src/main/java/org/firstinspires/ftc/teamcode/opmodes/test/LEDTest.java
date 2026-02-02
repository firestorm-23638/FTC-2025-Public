package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.Subsystem;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.Kicker;
import org.firstinspires.ftc.teamcode.subsystems.LED;
import org.firstinspires.ftc.teamcode.util.Color;
import org.firstinspires.ftc.teamcode.util.Util;

@TeleOp(name = "LED Test", group = "Tests")
public class LEDTest extends CommandOpMode {
    private LED led;
    private GamepadEx driver;
    private final double INCREMENT = 0.01;

    @Override
    public void initialize() {
        this.led = new LED(hardwareMap);
        this.driver = new GamepadEx(gamepad1);

        driver.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(()->{
            led.setColorAsDouble(led.getColorAsDouble() + INCREMENT);
        });
        driver.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(()->{
            led.setColorAsDouble(led.getColorAsDouble() - INCREMENT);
        });

        schedule(new RunCommand(() -> {
            telemetry.addData("ledPosition", led.getColorAsDouble());
            telemetry.update();
        }));

    }
}