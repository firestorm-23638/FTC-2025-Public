package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.arcrobotics.ftclib.command.button.Trigger;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.commands.ArcadeDrive;
import org.firstinspires.ftc.teamcode.commands.TurnToGoal;
import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.IndexerV2;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Kicker;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.util.Config;

@TeleOp
public class TeleOpNoTurret extends CommandOpMode {
    private Drivetrain drivetrain;
    private Intake intake;
    private IndexerV2 indexerV2;
//    private Kicker kicker;
    private GamepadEx operator;
    private GamepadEx driver;
    private Kicker kicker;
    private Shooter shooter;

    private double kickerPos = 0;
//    private Limelight limelight;
    private Aimer aimer;

    public void setSide() {
        Config.isRedAlliance = false;
    }

    public Pose startPose(){
        return new Pose(25.733, 123.2, Math.toRadians(315));
    }

    @Override
    public void initialize() {

        this.intake = new Intake(hardwareMap, telemetry);
        this.drivetrain = new Drivetrain(hardwareMap, new Pose());
        this.indexerV2 = new IndexerV2(hardwareMap, intake, telemetry);
//        this.kicker = new Kicker(hardwareMap, telemetry);
        this.driver = new GamepadEx(this.gamepad1);
        this.operator = new GamepadEx(this.gamepad2);
        this.kicker = new Kicker(hardwareMap, telemetry);
        this.shooter = new Shooter(hardwareMap, telemetry);
//        this.limelight = new Limelight(hardwareMap, drivetrain);
        setSide();
        this.aimer = new Aimer(drivetrain, !Config.isRedAlliance);
        double dir = Config.isRedAlliance ? 1 : -1;
        drivetrain.setDefaultCommand(new ArcadeDrive(drivetrain,
                () -> driver.getLeftX() * dir,
                () -> driver.getLeftY() * dir,
                () -> driver.getRightX()));


        // intake when left bumper held
        driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(intake.intakeBall())
                .whenReleased(intake.stop());

        // rotate to next slot when beam broken
        new Trigger(intake::isBeamBroken).and(driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER))
                .whenActive(new WaitCommand(200).andThen(indexerV2.rotate120Cmd(true)));

        // shoot ball
        driver.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(new SequentialCommandGroup(
                indexerV2.prepareToShootCmd(true),
                indexerV2.nearTarget(),
                kicker.pushBall(),
                indexerV2.rotateShootCmd(),
                indexerV2.nearTarget(),
                kicker.retract()
                ))
                .whenReleased(indexerV2.prepareToIntakeCmd(true));

        // Eject, rotate, and intake when jam detected
        new Trigger(intake :: checkJam).whenActive(
                new SequentialCommandGroup(
                        intake.ejectBall(),
                        indexerV2.rotate120Cmd(true),
                        new WaitCommand(300),
                        intake.intakeBall()

                )
        );

        // Continuously face the goal when left trigger is held more than halfway
        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) >= 0.5).whileActiveContinuous(
                new TurnToGoal(
                        drivetrain,
                        aimer,
                        () -> driver.getLeftX() * dir,
                        () -> driver.getLeftY() * dir)
        );
//        driver.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
//                .whenPressed(
//
//                        new RepeatThriceCommand(ShooterCommandFactory.shootArtifact(indexerV2, shooter, kicker)))
//                .whenReleased(ShooterCommandFactory.resetShooter(indexerV2, shooter, kicker));
//
//        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) >= 0.5)
//                .whenActive(
//                        new RepeatThriceCommand(ShooterCommandFactory.shootArtifactFar(indexer, shooter, kicker))
//                )
//
//                .whenInactive(ShooterCommandFactory.resetShooter(indexer, shooter, kicker));



        operator.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(indexerV2.rotate120Cmd(true));
        operator.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(indexerV2.rotate120Cmd(true));
        driver.getGamepadButton(GamepadKeys.Button.A).whenPressed(intake.ejectBall()).whenReleased(intake.stop());

        register(intake);
//        schedule(new InstantCommand(limelight::init));
        waitForStart();
        schedule(shooter.rampUp(1550));
        schedule(new RunCommand(telemetry::update));
        schedule(new RunCommand(()->{

            telemetry.addData("x", drivetrain.getPosition().getX());
            telemetry.addData("y", drivetrain.getPosition().getY());
            telemetry.addData("heading", drivetrain.getPosition().getHeadingRadians());
            telemetry.addData("kickerPos", kickerPos);


        }));
    }


}
