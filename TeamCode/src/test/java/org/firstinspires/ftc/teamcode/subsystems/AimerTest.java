package org.firstinspires.ftc.teamcode.subsystems;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.firstinspires.ftc.teamcode.util.Position;
import org.firstinspires.ftc.teamcode.util.Vect2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AimerTest {
    private Drivetrain drivetrain;
    private Aimer aimer;

    @BeforeEach
    public void setup() {
        drivetrain = mock(Drivetrain.class);
    }

    private void printAimerState(String testName, Position robotPos, double robotHeadingDegrees) {
        System.out.println("=== " + testName + " ===");
        System.out.println("Robot Position: (" + robotPos.getX() + ", " + robotPos.getY() + ")");
        System.out.println("Robot Heading: " + robotHeadingDegrees + " degrees");

        // Call periodic to cache all values
        aimer.periodic();

        // Print cached positions
        Vect2 shooterPos = aimer.getShooterPosition();
        Vect2 correctedGoalPos = aimer.getCorrectedGoalPosition();
        Vect2 correctedDistancePos = aimer.getCorrectedDistancePosition();

        System.out.println("Shooter Position: (" + shooterPos.getX() + ", " + shooterPos.getY() + ")");
        System.out.println("Corrected Goal Position: (" + correctedGoalPos.getX() + ", " + correctedGoalPos.getY() + ")");
        System.out.println("Corrected Distance Position: (" + correctedDistancePos.getX() + ", " + correctedDistancePos.getY() + ")");

        // Print cached distances and angles
        System.out.println("Distance from Goal: " + aimer.getDistanceFromGoal());
        System.out.println("Robot Yaw to Goal: " + aimer.getRobotYawToGoal(false) + " degrees");
        System.out.println("Turret Yaw to Goal: " + aimer.getTurretYawToGoal(false) + " degrees");

        // Print normalized turret angle
        double turretYaw = aimer.getTurretYawToGoal(false);
        double normalizedTurretAngle = Turret.ConvertToNormal(turretYaw - 180 + robotHeadingDegrees);
        System.out.println("Normalized Turret Angle: " + normalizedTurretAngle + " degrees");

        // Print hood and RPM
        System.out.println("Hood Angle: " + aimer.getHoodAngleByDistance());
        System.out.println("Shooter RPM: " + aimer.getShooterRPMByDistance());
        System.out.println();
    }

    @Test
    public void turnsToGoalBlue() {
        double headingDegrees = 315;
        Position robotPos = new Position(25.733, 123.2, Math.toRadians(headingDegrees));

        when(drivetrain.getPosition()).thenReturn(robotPos);
        when(drivetrain.getVelocity()).thenReturn(new Position(0, 0, 0));

        aimer = new Aimer(drivetrain, true);
        printAimerState("turnsToGoalBlue", robotPos, headingDegrees);
    }

    @Test
    public void findAutoShootingAngleOneRed() {
        double headingDegrees = 300;
        Position robotPos = new Position(100, 99, Math.toRadians(headingDegrees));

        when(drivetrain.getPosition()).thenReturn(robotPos);
        when(drivetrain.getVelocity()).thenReturn(new Position(0, 0, 0));

        aimer = new Aimer(drivetrain, false);
        printAimerState("findAutoShootingAngleOneRed", robotPos, headingDegrees);
    }

    @Test
    public void findAutoShootingAngleTwoRed() {
        double headingDegrees = 300;
        Position robotPos = new Position(88.800, 111.427, Math.toRadians(headingDegrees));

        when(drivetrain.getPosition()).thenReturn(robotPos);
        when(drivetrain.getVelocity()).thenReturn(new Position(0, 0, 0));

        aimer = new Aimer(drivetrain, false);
        printAimerState("findAutoShootingAngleTwoRed", robotPos, headingDegrees);
    }

    @Test
    public void findAutoShootingAngleOneBlue() {
        double headingDegrees = 225;
        Position robotPos = new Position(53.000, 94.000, Math.toRadians(headingDegrees));

        when(drivetrain.getPosition()).thenReturn(robotPos);
        when(drivetrain.getVelocity()).thenReturn(new Position(0, 0, 0));

        aimer = new Aimer(drivetrain, true);
        printAimerState("findAutoShootingAngleOneBlue", robotPos, headingDegrees);
    }

    @Test
    public void findAutoShootingAngleTwoBlue() {
        double headingDegrees = 225;
        Position robotPos = new Position(58, 108, Math.toRadians(headingDegrees));

        when(drivetrain.getPosition()).thenReturn(robotPos);
        when(drivetrain.getVelocity()).thenReturn(new Position(0, 0, 0));

        aimer = new Aimer(drivetrain, true);
        printAimerState("findAutoShootingAngleTwoBlue", robotPos, headingDegrees);
    }

    @Test
    public void turnsToGoalRedCenter() {
        double headingDegrees = 0;
        Position robotPos = new Position(72, 72, Math.toRadians(headingDegrees));

        when(drivetrain.getPosition()).thenReturn(robotPos);
        when(drivetrain.getVelocity()).thenReturn(new Position(0, 0, 0));

        aimer = new Aimer(drivetrain, false);
        printAimerState("turnsToGoalRedCenter", robotPos, headingDegrees);
    }

    @Test
    public void turnsToGoalRedFar() {
        double headingDegrees = 225;
        Position robotPos = new Position(72, 22, Math.toRadians(headingDegrees));

        when(drivetrain.getPosition()).thenReturn(robotPos);
        when(drivetrain.getVelocity()).thenReturn(new Position(0, 0, 0));

        aimer = new Aimer(drivetrain, false);
        printAimerState("turnsToGoalRedFar", robotPos, headingDegrees);
    }

    @Test
    public void turnsToGoalBlueClose() {
        double headingDegrees = 180;
        Position robotPos = new Position(72.45714285714284, 23.08571428571428, Math.toRadians(headingDegrees));

        when(drivetrain.getPosition()).thenReturn(robotPos);
        when(drivetrain.getVelocity()).thenReturn(new Position(0, 0, 0));

        aimer = new Aimer(drivetrain, true);
        printAimerState("turnsToGoalBlueClose", robotPos, headingDegrees);
    }
}
