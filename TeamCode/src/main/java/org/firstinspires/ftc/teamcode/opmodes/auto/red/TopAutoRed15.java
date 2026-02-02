package org.firstinspires.ftc.teamcode.opmodes.auto.red;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.ParallelRaceGroup;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.arcrobotics.ftclib.command.WaitUntilCommand;
import com.arcrobotics.ftclib.command.button.Trigger;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.opmodes.auto.paths.TopRed15Paths;
import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Hood;
import org.firstinspires.ftc.teamcode.subsystems.IndexerV2;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Kicker;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.util.PathBundle;
import org.firstinspires.ftc.teamcode.util.Vect2;

@Autonomous
public class TopAutoRed15 extends CommandOpMode {
    protected Drivetrain drivetrain;
    protected Shooter shooter;
    protected Intake intake;
    protected Kicker kicker;
    protected IndexerV2 indexerV2;
    protected Limelight limelight;
    protected Turret turret;
    protected Hood hood;
    protected Aimer aimer;
    protected PathBundle paths;
    int waitBeforeOuttake = 1000;

    boolean careAboutOrder = false;

    protected PathBundle createPaths(Drivetrain drivetrain) {
        PathBundle paths = new TopRed15Paths();
        paths.createPaths(drivetrain);
        return paths;
    }

    protected Pose getStartingPose() {
        return new Pose(119.38, 128.8, Math.toRadians(225));
    }

    protected Command followAndIntake(String pathname) {
        return new ParallelCommandGroup(
                paths.followPath(pathname),
                intake.intakeBall()
        );
    }

    protected Command followAndIntake(String pathname, String pattern) {
        return new ParallelCommandGroup(
                paths.followPath(pathname, 0.7),
                intake.intakeBall()
        ).andThen(
                indexerV2.setSlotColorsCmd(pattern)
//                indexerV2.goToBestStartingLocationCmd()
        );
    }

    protected Command prepForFirstShoot() {
        return new SequentialCommandGroup(
                shooter.rampUp(1925),
                indexerV2.prepareToShootCmd(true),
                indexerV2.nearTarget().withTimeout(1000),
                kicker.pushBall(),
                kicker.pushBall()
        );
    }

    protected Command prepForShoot() {
        return new SequentialCommandGroup(
                shooter.rampUp(1950),
                indexerV2.prepareToShootCmd(true),
                indexerV2.nearTarget().withTimeout(1000),
                kicker.pushBall(),
                kicker.pushBall()
        );
    }

    protected Command prepForLastShoot() {
        return new SequentialCommandGroup(
                shooter.rampUp(1900),
                indexerV2.prepareToShootCmd(true),
                indexerV2.nearTarget().withTimeout(1000),
                kicker.pushBall(),
                kicker.pushBall()
        );
    }

    protected Command shootBalls() {
        return new SequentialCommandGroup(
                indexerV2.rotateShootCmd(),
                indexerV2.nearTarget().withTimeout(1000)
        );
    }

    protected Command readyIntake() {
        return new ParallelCommandGroup(
                kicker.retract(),
                indexerV2.prepareToIntakeCmd(true)
        );
    }

    protected Command lookAtObelisk() {
        return new ParallelRaceGroup(
                new RunCommand(() -> turret.facePoint(new Vect2(72, 144)), turret).withTimeout(2000),
                new WaitUntilCommand(() -> limelight.readObelisk(1) != null)
        ).asProxy();
    }

//    protected Command shootBallsSlow() {
//        return new SelectCommand(() -> ShooterCommandFactoryV2.shootArtifactSlowly(indexerV2, shooter, kicker, aimer.getShooterRPMByDistance()))
//                .andThen(ShooterCommandFactoryV2.resetShooter(indexerV2, shooter, kicker));
//    }

    protected boolean isBlue() {
        return false;
    }

//    protected double getInitialTurretAngle() {
//        return -70.10479094986184;
//    }

//    protected double getLastTurretAngle() {
//        return -92.58588130736126;
//    }

    @Override
    public void initialize() {
        this.drivetrain = Drivetrain.getInstance(hardwareMap, getStartingPose(), true);
        paths = createPaths(drivetrain);
        this.intake = new Intake(hardwareMap, telemetry);
        this.indexerV2 = new IndexerV2(hardwareMap, intake, telemetry);
        this.shooter = new Shooter(hardwareMap, telemetry);
        this.kicker = new Kicker(hardwareMap, telemetry);
        this.limelight = new Limelight(hardwareMap, drivetrain);
        this.aimer = new Aimer(drivetrain, isBlue());
        this.turret = new Turret(hardwareMap, drivetrain, aimer, telemetry);
        this.hood = new Hood(hardwareMap, aimer);
        aimer.periodic();
        new Trigger(intake::isBeamBroken).and(new Trigger(intake::isIntaking))
                .whenActive(indexerV2.rotate120Cmd(false));

        register(drivetrain, indexerV2, shooter, intake, kicker);
        turret.setDefaultCommand(new RunCommand(() -> turret.faceGoal(), turret));
        hood.setDefaultCommand(new RunCommand(() -> hood.setPosition(aimer.getHoodAngleByDistance()), hood));
        waitForStart();
        schedule(new RunCommand(aimer::periodic));
        Command auto = new SequentialCommandGroup(

                new ParallelCommandGroup(
                        prepForShoot(),
                        paths.followPath("scorePreload")
                ),
                // shoot preload
                new WaitCommand(350),
                shootBalls(),
//                new WaitCommand(1000),



                // pick up first
                new ParallelCommandGroup(
                        readyIntake(),
                        paths.followPath("goToFirst"),
                        intake.intakeBall()
//                        lookAtObelisk().withTimeout(2000)
                ),
                followAndIntake("pickUpFirst", "GPP"),
                new WaitCommand(150),



                // shoot first
                new ParallelCommandGroup(
//                        intake.intakeBall().withTimeout(waitBeforeOuttake).andThen(intake.ejectBall().withTimeout(150)),
                        paths.followPath("scoreFirst"),
                        prepForFirstShoot()
                ),

                new ParallelCommandGroup(
                        new WaitCommand(350),
                        intake.stop()
                        ),
                new WaitCommand(200),
                shootBalls(),
                new WaitCommand(150),
                intake.intakeBall(),


//                 pick up second
                        followAndIntake("openGate"),
                        new WaitCommand(500),


                followAndIntake("spawnCampGate"),
                new WaitCommand(2000),

//                 shoot second
                aimer.changeOffsetCmd(-10),
                new ParallelCommandGroup(
                        paths.followPath("scoreSecond"),
                        prepForShoot()
                ),


                new ParallelCommandGroup(
                        new WaitCommand(300),
                        intake.stop()
                ),
                shootBalls(),
                new WaitCommand(150),


                //pick up third
                new ParallelCommandGroup(
                        readyIntake(),
                        paths.followPath("goToThird"),
                        intake.intakeBall()
                ),
                followAndIntake("pickUpThird", "PPG"),
                new WaitCommand(350),

                // shoot third
                new ParallelCommandGroup(
//                        intake.intakeBall().withTimeout(waitBeforeOuttake).andThen(intake.ejectBall().withTimeout(150)),
                        paths.followPath("scoreThird"),
                        prepForShoot()
                ),

                new ParallelCommandGroup(
                        new WaitCommand(350),
                        intake.stop()
                ),
                shootBalls(),
                new WaitCommand(150),


                //fourth group
                new ParallelCommandGroup(
                        readyIntake(),
                        paths.followPath("goToFourth"),
                        intake.intakeBall()
                ),
                followAndIntake("pickUpFourth", "PPG"),
                new WaitCommand(150),

                // shoot fourth
                aimer.changeOffsetCmd(10),
                new ParallelCommandGroup(
//                        intake.intakeBall().withTimeout(waitBeforeOuttake).andThen(intake.ejectBall().withTimeout(150)),
                        paths.followPath("scoreFourth"),
                        prepForLastShoot()
                        //                        new InstantCommand(() -> turret.setAngle(getLastTurretAngle()), turret)
                ),

                intake.stop(),

                shootBalls()


        );

        schedule(auto);
    }
}
