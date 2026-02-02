package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SelectCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.arcrobotics.ftclib.command.button.Trigger;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.command_factory.ShooterCommandFactoryV2;
import org.firstinspires.ftc.teamcode.commands.ArcadeDrive;
import org.firstinspires.ftc.teamcode.commands.RepeatThriceCommand;
import org.firstinspires.ftc.teamcode.commands.TurnToGoal;
import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Hood;
import org.firstinspires.ftc.teamcode.subsystems.IndexerV2;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Kicker;
import org.firstinspires.ftc.teamcode.subsystems.LED;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.util.Config;
import org.firstinspires.ftc.teamcode.util.Util;

@TeleOp(name = "Red Test", group = "Tests")
public class RedTest extends CommandOpMode {
    private Drivetrain drivetrain;
    private Intake intake;
    private IndexerV2 indexerV2;
    //    private Kicker kicker;
    private GamepadEx operator;
    private GamepadEx driver;
    private Kicker kicker;
    private double kickerPos = 0;
    //    private Limelight limelight;
    private Shooter shooter;
    private Hood hood;
    private Turret turret;
    private Aimer aimer;
    private final int MAX_RPM = 6000;
    private double shooterTargetRPM = 2000;
    private final int RPM_INCREMENT = 25;
    private long lastTelemetryUpdate = 0;

    public void setSide() {
        Config.isRedAlliance = false;
    }

    public Pose startPose() {
        return new Pose(119.38, 128.8, Math.toRadians(225));
    }

    private double getShooterTargetRPM() {
        return shooterTargetRPM;
    }

    @Override
    public void initialize() {
        this.driver = new GamepadEx(this.gamepad1);
        this.operator = new GamepadEx(this.gamepad2);

        this.drivetrain = Drivetrain.getInstance(hardwareMap, startPose(), true);
        this.intake = new Intake(hardwareMap, telemetry);
        this.indexerV2 = new IndexerV2(hardwareMap, intake, telemetry);
        this.shooter = new Shooter(hardwareMap, telemetry);
        this.aimer = new Aimer(drivetrain, false);
        this.kicker = new Kicker(hardwareMap, telemetry);
        this.turret = new Turret(hardwareMap, drivetrain, aimer, telemetry);
        this.hood = new Hood(hardwareMap, aimer);
        aimer.periodic();
        double MAX_SHOOTER_RPM = 4100;
        double dir = 1; // blue dir

        drivetrain.setDefaultCommand(new ArcadeDrive(drivetrain,
                () -> driver.getLeftX() * dir,
                () -> driver.getLeftY() * dir,
                () -> driver.getRightX()));

        // intake when left bumper held
        driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whileHeld(intake.intakeBall())
                .whenReleased(intake.stop());

        // intake when left bumper held
        driver.getGamepadButton(GamepadKeys.Button.A).whileHeld(intake.ejectBall())
                .whenReleased(intake.stop());

        // rotate to next slot when beam broken
        new Trigger(intake::isBeamBroken).and(driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER))
                .whenActive(
//                    if (!indexerV2.isFull()) {
                        indexerV2.rotate120Cmd(true)
//                    }
                );

        // adjust shooter velocity
        driver.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(() -> {
            shooterTargetRPM += RPM_INCREMENT;
            shooterTargetRPM = Util.clamp(shooterTargetRPM, 0, MAX_SHOOTER_RPM);
        });

        driver.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(() -> {
            shooterTargetRPM -= RPM_INCREMENT;
            shooterTargetRPM = Util.clamp(shooterTargetRPM, 0, MAX_SHOOTER_RPM);
        });

        operator.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whenPressed(
                        aimer.changeOffsetCmd(-1)
                );

        operator.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(
                        aimer.changeOffsetCmd(1)
                );

//        driver.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(()->{
//            shooter.setRPM(shooterTargetRPM);
//        });

        // adjust hood

        final float HOOD_INCREMENT_DEGREES = 1;

        // increases hood position
        driver.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(
                new InstantCommand(() -> hood.setPosition(hood.getHoodAngle() + HOOD_INCREMENT_DEGREES), hood)
        );


        // decreases hood position
        driver.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(
                new InstantCommand(() -> hood.setPosition(hood.getHoodAngle() - HOOD_INCREMENT_DEGREES), hood)
        );

        // push balls into shooter when right bumper pressed
        driver.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(
                new SelectCommand(() -> ShooterCommandFactoryV2.rapidFire(indexerV2, shooter, kicker, getShooterTargetRPM()))
                        .andThen(kicker.retract()));

        // Eject, rotate, and intake when jam detected
        new Trigger(intake::checkJam).whenActive(
                new SequentialCommandGroup(
                        intake.ejectBall(),
                        indexerV2.rotate120Cmd(true),
                        new WaitCommand(300),
                        intake.intakeBall()

                )
        );


        /*
        driver.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenPressed(

                        new RepeatThriceCommand(ShooterCommandFactoryV2.shootArtifact(indexerV2, shooter, kicker)))
                .whenReleased(ShooterCommandFactoryV2.resetShooter(indexerV2, shooter, kicker));
*/
        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) >= 0.5)
                .whenActive(
                        new SelectCommand(() -> ShooterCommandFactoryV2.shootArtifactFar(indexerV2, shooter, kicker, this::getShooterTargetRPM))
                );

//        operator.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(indexerV2.rotate120Cmd(true));
//        operator.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(indexerV2.rotate120Cmd(true));

        driver.getGamepadButton(GamepadKeys.Button.A).whenPressed(intake.ejectBall()).whenReleased(intake.stop());

        register(intake, indexerV2, shooter, turret);
        waitForStart();

        schedule(new RunCommand(() -> {
            aimer.periodic();
            turret.faceGoal();

            long now = System.currentTimeMillis();
            if (now - lastTelemetryUpdate > 250) {
                //            hood.setPosition(aimer.getHoodAngleByDistance());
                telemetry.addData("x", drivetrain.getPosition().getX());
                telemetry.addData("y", drivetrain.getPosition().getY());
                //            telemetry.addData("heading", drivetrain.getPosition().getHeadingRadians());
                telemetry.addData("distanceFromGoal", aimer.getDistanceFromGoal());
                //            telemetry.addData("kickerPos", kickerPos);
                //            telemetry.addData("beamBreakBroken", intake.isBeamBroken());
                telemetry.addData("indexerPos", indexerV2.getPosition());
                //            telemetry.addData("isIntaking", intake.isIntaking());
                telemetry.addData("inputtedShooterRPM", shooterTargetRPM);
                telemetry.addData("shooterRPM", shooter.getSpeed());
                telemetry.addData("hoodAngle", hood.getHoodAngle());
                telemetry.addData("turretAngle", turret.currentRotDeg);
                telemetry.addData("turretPow", turret.getTurretPower());
                telemetry.addData("turretTick", turret.getCurrentTick());
                lastTelemetryUpdate = now;
                telemetry.update();
            }
        }));
    }

    @Override
    public void waitForStart() {
        super.waitForStart();
    }

}
