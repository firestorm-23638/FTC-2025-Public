package org.firstinspires.ftc.teamcode.opmodes.auto.red;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.ParallelRaceGroup;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitUntilCommand;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.opmodes.auto.paths.BottomRed18Paths;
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
public class BottomAutoRed18 extends CommandOpMode {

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

//    protected Limelight limelight;
//    protected PathBundle paths;

    boolean careAboutOrder = false;

    protected PathBundle createPaths(Drivetrain drivetrain) {
        PathBundle paths = new BottomRed18Paths();
        paths.createPaths(drivetrain);
        return paths;
    }

    protected Pose getStartingPose() {
        return new Pose(79.3,9,0);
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


    protected Command prepForShoot() {
        return new SequentialCommandGroup(
                shooter.rampUp(2120),
                indexerV2.prepareToShootCmd(true),
                indexerV2.nearTarget().withTimeout(1000),
                kicker.pushBall(),
                kicker.pushBall()
        );
    }

    protected Command prepForFirstShoot() {
        return new SequentialCommandGroup(
                shooter.rampUp(2140),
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
                new RunCommand(() -> turret.facePoint(new Vect2(72, 144)), turret),
                new WaitUntilCommand(() -> limelight.readObelisk(1) != null)
        ).asProxy().withTimeout(2000);
    }

    @Override
    public void initialize() {

        this.drivetrain = Drivetrain.getInstance(hardwareMap, getStartingPose(), true);
        paths = createPaths(drivetrain);
        this.intake = new Intake(hardwareMap, telemetry);
        this.indexerV2 = new IndexerV2(hardwareMap, intake, telemetry);
        this.shooter = new Shooter(hardwareMap, telemetry);
        this.kicker = new Kicker(hardwareMap, telemetry);
//        this.limelight = new Limelight(hardwareMap, drivetrain);

        register(drivetrain, indexerV2, shooter, intake, kicker);
//        turret.setDefaultCommand(new RunCommand(() -> turret.faceGoal(), turret));
//        hood.setDefaultCommand(new RunCommand(() -> hood.setPosition(aimer.getHoodAngleByDistance()), hood));
        waitForStart();

        Command auto = new SequentialCommandGroup(
            prepForShoot(),
            // shoot preload
            shootBalls(),

            new ParallelCommandGroup(
                    paths.followPath( "goToFirst"),
                    readyIntake()
            ),

            // pick up first
            followAndIntake("pickUpFirst"),

            // shoot first
            new ParallelCommandGroup(
                intake.ejectBall(),
                paths.followPath("scoreFirst"),
                prepForShoot()
            ),
            shootBalls(),

            // pick up second
            // TODO: add scan obelisk
                new ParallelCommandGroup(
                        paths.followPath( "goToSecond"),
                        readyIntake()
                ),
            followAndIntake("pickUpSecond", "PGP"),
                // shoot second
            new ParallelCommandGroup(
                paths.followPath("scoreSecond"),
                prepForShoot()
            ),
            shootBalls(),

            //pick up third

            // pick up fourth
            followAndIntake("pickUpFourth", "PPG"),

            //shoot fourth
            new ParallelCommandGroup(
                paths.followPath("scoreFourth"),
                prepForShoot()
            ),
            shootBalls(),

            //pick up fifth
            followAndIntake("pickUpFifth"),

            //shoot fifth
            new ParallelCommandGroup(
                paths.followPath("scoreFifth"),
                prepForShoot()
            ),
            shootBalls(),

            //leave
            paths.followPath("leave")
        );

        schedule(auto);


    }
}
