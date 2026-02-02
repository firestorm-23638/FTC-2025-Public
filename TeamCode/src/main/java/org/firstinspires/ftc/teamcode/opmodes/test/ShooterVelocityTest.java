package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.subsystems.Kicker;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

@TeleOp(name = "Shooter Velocity Test", group = "Velocity Tests")
public class ShooterVelocityTest extends CommandOpMode {
    private Shooter shooter;
    private Kicker kicker;
    private GamepadEx driver;
    private int RPM = 3000;
    private final int RPM_INCREMENT = 50;
    @Override
    public void initialize() {
        this.shooter = new Shooter(hardwareMap, telemetry);

        driver.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(() -> {
            RPM += RPM_INCREMENT;
        });

        driver.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(() -> {
            RPM -= RPM_INCREMENT;
        });



        register(shooter);
        waitForStart();

        schedule(shooter.shootBall(RPM));
        schedule(new RunCommand(telemetry::update));
    }
}
