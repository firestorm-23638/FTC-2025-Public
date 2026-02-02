package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SelectCommand;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.arcrobotics.ftclib.command.button.Trigger;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.command_factory.ShooterCommandFactoryV2;
import org.firstinspires.ftc.teamcode.commands.ArcadeDrive;
import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Hood;
import org.firstinspires.ftc.teamcode.subsystems.IndexerV2;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Kicker;
import org.firstinspires.ftc.teamcode.subsystems.LED;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.util.Color;
import org.firstinspires.ftc.teamcode.util.Config;

import java.util.concurrent.atomic.AtomicInteger;

@TeleOp(name = "Blue TeleOp", group = "TeleOp")
public class BlueTeleOp extends CommandOpMode {
    private GamepadEx driver;
    private GamepadEx operator;

    private Drivetrain drivetrain;
    private IndexerV2 indexer;
    private Shooter shooter;
    private Aimer aimer;
    private Hood hood;
    private Kicker kicker;
    private Intake intake;
    private Turret turret;
    private LED led;
    private long lastTelemetryUpdate = 0;

    public void setSide() {
        Config.isRedAlliance = false;
    }

    public Pose startPose(){
        return new Pose(29, 129, Math.toRadians(315));
    }

    public void refreshLEDColor() {
        if (indexer.isFull()) {
            led.setColor(Color.BRIGHT_GREEN);
        } else {
            led.setColor(Color.BLACK);
        }
    }

    public double getSpeed() {
        double speed = aimer.getShooterRPMByDistance();

        if (speed > 2700) {
            return 2700;
        }

        return speed;
    }

    @Override
    public void initialize() {
        setSide();
        driver = new GamepadEx(this.gamepad1);
        operator = new GamepadEx(this.gamepad2);

        Pose startingPose = Drivetrain.getStoredPose(startPose());
        // Recreate the drivetrain each OpMode so the Pedro follower starts clean, but continue
        // from the last known pose (stored during auto) for correct field-oriented driving.
        this.drivetrain = Drivetrain.getInstance(hardwareMap, startingPose, true);
        this.intake = new Intake(hardwareMap, telemetry);
        this.indexer = new IndexerV2(hardwareMap, intake, telemetry);
        this.shooter = new Shooter(hardwareMap, telemetry);
        this.aimer = new Aimer(drivetrain, !Config.isRedAlliance);
        this.kicker = new Kicker(hardwareMap, telemetry);
        this.turret = new Turret(hardwareMap, drivetrain, aimer, telemetry);
        this.hood = new Hood(hardwareMap, aimer);
        this.led = new LED(hardwareMap);
        aimer.periodic();

        /* default commands */
        double dir = Config.isRedAlliance ? 1 : -1;
        drivetrain.setDefaultCommand(new ArcadeDrive(drivetrain,
            () -> driver.getLeftX() * dir,
            () -> driver.getLeftY() * dir,
            () -> driver.getRightX()
        ));

        turret.setDefaultCommand(new RunCommand(()-> turret.faceGoal(), turret));
        hood.setDefaultCommand(new RunCommand(()-> hood.setPosition(aimer.getHoodAngleByDistance()), hood));
        shooter.setDefaultCommand(new RunCommand(()-> shooter.setRPM(getSpeed()), shooter));

        operator.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(
                        aimer.changeOffsetCmd(-1)
                );

        operator.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(
                        aimer.changeOffsetCmd(1)
                );

        /* Gamepad Bindings */
        driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
            .whenPressed(intake.intakeBall())
            .whenReleased(intake.stop());

        driver.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whenPressed(
                        aimer.changeOffsetCmd(-1)
                );

        driver.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(
                        aimer.changeOffsetCmd(1)
                );

        driver.getGamepadButton(GamepadKeys.Button.A)
            .whenPressed(intake.ejectBall())
            .whenReleased(intake.stop());

        driver.getGamepadButton(GamepadKeys.Button.Y).whenPressed(()->{
            drivetrain.setPose(startPose());
        });

        driver.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
            .whenPressed(
                new SelectCommand(()->ShooterCommandFactoryV2.rapidFire(indexer, shooter, kicker))
                    .andThen(kicker.retract())
                    .whenFinished(()->led.setColor(Color.BLACK))
            );

        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) >= 0.5)
            .whenActive(
                new SelectCommand(()->ShooterCommandFactoryV2.shootArtifactFar(indexer, shooter, kicker))
                        .andThen(ShooterCommandFactoryV2.resetShooter(indexer, shooter, kicker))
            );

        /* Automatic Triggers */
        new Trigger(intake::isBeamBroken).and(driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)).and(new Trigger(() -> !indexer.isFull()))
            .whenActive(indexer.setCurrentSlotColorCmd().andThen(indexer.rotate120Cmd(false)));

        new Trigger(intake::isBeamBroken).and(new Trigger(() -> !indexer.isFull())).whenActive(new InstantCommand(() -> led.setColor(Color.LAVA))
                .andThen(new WaitCommand(250),
                        new InstantCommand(() -> led.setColor(Color.BLACK))));

        new Trigger(indexer::isFull)
            .whenActive(kicker.pushBall());

        register(indexer, kicker, intake);
        waitForStart();
        schedule(kicker.retract());

        schedule(new RunCommand(() -> {
            aimer.periodic();
            if (indexer.isFull()) {
                led.setColor(Color.BRIGHT_GREEN);
            }

            // Throttle telemetry to every 250ms to reduce loop time
            long now = System.currentTimeMillis();
            if (now - lastTelemetryUpdate > 250) {
                telemetry.addData("x", drivetrain.getPosition().getX());
                telemetry.addData("y", drivetrain.getPosition().getY());
                telemetry.addData("distanceFromGoal", aimer.getDistanceFromGoal());
                telemetry.addData("indexerPos", indexer.getPosition());
                telemetry.addData("shooterRPM", shooter.getSpeed());
                telemetry.addData("hoodAngle", hood.getHoodAngle());
                telemetry.addData("turretAngle", turret.currentRotDeg);
                telemetry.addData("angularVelocity", drivetrain.getFollower().getAngularVelocity());
                telemetry.addData("calculatedAngularVelocity", drivetrain.getCalculatedAngularVelocity());
                telemetry.update();
                lastTelemetryUpdate = now;
            }
        }));
    }
}
