package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.ArcadeDrive;
import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.Config;
import org.firstinspires.ftc.teamcode.util.LaunchParams;

@TeleOp(name = "Aimer Test", group = "Tests")
public class AimerTest extends CommandOpMode {
    private GamepadEx driver;
    private Drivetrain drivetrain;
    private Aimer aimer;
    private boolean isSlow = false;
    public void setSide() {
        Config.isRedAlliance = false;
    }

    @Override
    public void initialize() {
        this.driver = new GamepadEx(gamepad1);
        this.drivetrain = new Drivetrain(hardwareMap, new Pose());
        this.aimer = new Aimer(drivetrain, true);

        setSide();

        double dir = Config.isRedAlliance ? 1 : -1;
        final float slowFactor = .15f;

        driver.getGamepadButton(GamepadKeys.Button.A).whenPressed(
                () -> {
                    isSlow = true;
                }
        );

        driver.getGamepadButton(GamepadKeys.Button.A).whenReleased(
                () -> {
                    isSlow = false;
                }
        );

        float speed = (isSlow ? slowFactor : 1);

        drivetrain.setDefaultCommand(new ArcadeDrive(drivetrain,
                () -> driver.getLeftX() * dir * speed,
                () -> driver.getLeftY() * dir * speed,
                () -> driver.getRightX() * speed
        ));

        this.driver.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenPressed(
                        new RunCommand(
                                () -> {
                                    LaunchParams params = aimer.aimTurret();
                                    double yawRadians = params.yawRadians;
                                    drivetrain.rotateTo(yawRadians);
                                }
                        )
                );

        schedule(new RunCommand(()->{
            telemetry.addData("heading", drivetrain.getPosition().getHeadingDegrees());
            telemetry.update();
        }));
    }

}
