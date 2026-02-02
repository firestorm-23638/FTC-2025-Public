package org.firstinspires.ftc.teamcode.command_factory;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.subsystems.Indexer;
import org.firstinspires.ftc.teamcode.subsystems.IndexerV2;
import org.firstinspires.ftc.teamcode.subsystems.Kicker;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import java.util.function.DoubleSupplier;

// TODO: Update with new kicker logic, replaced push ball with extend; this logic will not work

public class ShooterCommandFactoryV2 {

    public static Command shootArtifact(IndexerV2 indexer, Shooter shooter, Kicker kicker) {
        return new SequentialCommandGroup(
            new ParallelCommandGroup(
                shooter.shootBall(1550).raceWith(shooter.waitUntilFast(1550))
            ),
            indexer.resetBallCountCmd()
        );
    }

    public static Command shootArtifact(IndexerV2 indexer, Shooter shooter, Kicker kicker, double targetSpeed) {
        return new SequentialCommandGroup(
            indexer.prepareToShootCmd(true),
            shooter.shootBall(targetSpeed).raceWith(shooter.waitUntilFast(targetSpeed).withTimeout(10000)),
            indexer.nearTarget().withTimeout(500),
            kicker.pushBall(),
            kicker.pushBall(),
            indexer.rotateShootCmd(),
            indexer.nearTarget().withTimeout(1500),
            kicker.retract(),
            indexer.resetBallCountCmd()
        );
    }

    public static Command shootArtifact(IndexerV2 indexer, Shooter shooter, Kicker kicker, DoubleSupplier speedSupplier) {
        double speed = speedSupplier.getAsDouble();
        return shootArtifact(indexer, shooter, kicker, speed);
    }

    public static Command shootArtifactSlowly(IndexerV2 indexer, Shooter shooter, Kicker kicker, double targetSpeed) {
        return new SequentialCommandGroup(
                indexer.prepareToShootCmd(true),
                shooter.shootBall(targetSpeed).raceWith(shooter.waitUntilFast(targetSpeed).withTimeout(10000)),
                indexer.nearTarget().withTimeout(500),
                kicker.pushBall(),
                kicker.pushBall(),
                new WaitCommand(400),
                indexer.rotateShootCmd(),
                indexer.nearTarget().withTimeout(1500),
                kicker.retract(),
                indexer.resetBallCountCmd()
        );
    }

    public static Command rapidFire(IndexerV2 indexer, Shooter shooter, Kicker kicker, double targetSpeed) {
        return new SequentialCommandGroup(
            new ParallelCommandGroup(
                kicker.safeExtend(),
                shooter.shootBall(targetSpeed).raceWith(shooter.waitUntilFast(targetSpeed).withTimeout(10000))
            ),
            indexer.rotateShootCmd(),
            indexer.nearTarget().withTimeout(1500),
            indexer.resetBallCountCmd(),
            kicker.retract()
        );
    }

    public static Command rapidFire(IndexerV2 indexer, Shooter shooter, Kicker kicker) {
        return new SequentialCommandGroup(
            kicker.safeExtend(),
            indexer.rotateShootCmd(),
            indexer.nearTarget().withTimeout(1500),
            indexer.resetBallCountCmd(),
            kicker.retract()
        );
    }


    public static Command shootArtifactFar(IndexerV2 indexer, Shooter shooter, Kicker kicker, double targetSpeed) {
        return new SequentialCommandGroup(
            new ParallelCommandGroup(
                shooter.shootBall(targetSpeed).raceWith(shooter.waitUntilFast(targetSpeed).withTimeout(5000)),
                indexer.setMaxPowerCmd(0.65),
                kicker.safeExtend()
            ),
            indexer.rotateShootCmd(),
            indexer.nearTarget().withTimeout(1000),
            indexer.setMaxPowerCmd(1),
            indexer.resetBallCountCmd(),
            kicker.retract()

        );
    }

    public static Command shootArtifactFar(IndexerV2 indexer, Shooter shooter, Kicker kicker) {
        return new SequentialCommandGroup(
            new ParallelCommandGroup(
                indexer.setMaxPowerCmd(0.65),
                kicker.safeExtend()
            ),
            indexer.rotateShootCmd(),
            indexer.nearTarget().withTimeout(1000),
            indexer.setMaxPowerCmd(1),
            indexer.resetBallCountCmd(),
            kicker.retract()

        );
    }

    public static Command shootArtifactFar(IndexerV2 indexer, Shooter shooter, Kicker kicker, DoubleSupplier speedSupplier) {
        double speed = speedSupplier.getAsDouble();
        return shootArtifactFar(indexer, shooter, kicker, speed);
    }


    public static Command resetShooter(IndexerV2 indexer, Shooter shooter, Kicker kicker) {

        return new SequentialCommandGroup(
            kicker.retract()
        );
    }


    public static Command revUpForAuto(IndexerV2 indexer, Shooter shooter, Kicker kicker) {

        return new SequentialCommandGroup(
            kicker.retract()
        );


    }

    /**
     * Shoots three artifacts by rotating the indexer one slot at a time and waiting for the shooter
     * to get back up to speed between shots.
     * @param indexer The indexer subsystem
     * @param shooter The shooter subsystem
     * @param kicker The kicker subsystem
     * @param targetSpeed The target shooter RPM
     * @return Command sequence to shoot all three artifacts
     */
    public static Command shootThreeArtifacts(IndexerV2 indexer, Shooter shooter, Kicker kicker, double targetSpeed) {
        return new SequentialCommandGroup(
            // Prepare for first shot
            indexer.prepareToShootCmd(true),
            shooter.shootBall(targetSpeed).raceWith(shooter.waitUntilFast(targetSpeed).withTimeout(5000)),
            indexer.nearTarget().withTimeout(500),
            kicker.pushBall(),

            indexer.rotate120Cmd(true),
            indexer.nearTarget().withTimeout(500),


            shooter.waitUntilFast(targetSpeed).withTimeout(2000),

            indexer.rotate120Cmd(true),
            indexer.nearTarget().withTimeout(500),

            shooter.waitUntilFast(targetSpeed).withTimeout(2000),

            indexer.rotate120Cmd(true),
            indexer.nearTarget().withTimeout(500),

            kicker.retract(),

            indexer.prepareToIntakeCmd(true),
            indexer.resetBallCountCmd()
        );
    }
}
