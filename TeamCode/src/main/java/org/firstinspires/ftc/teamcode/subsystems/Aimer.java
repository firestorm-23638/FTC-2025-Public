package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.util.LaunchParams;
import org.firstinspires.ftc.teamcode.util.Position;
import org.firstinspires.ftc.teamcode.util.Vect2;
import org.firstinspires.ftc.teamcode.util.Vect3;
import org.firstinspires.ftc.teamcode.util.shooter.BlueShooterConfig;
import org.firstinspires.ftc.teamcode.util.shooter.RedShooterConfig;
import org.firstinspires.ftc.teamcode.util.shooter.ShooterConfig;

// index is radius; start at index+1
public class Aimer {
    private static final double LOOK_AHEAD_DT = 0.2;
    private static final double FAR_GOAL_Y_THRESHOLD = 48;
    private final Vect3 blueGoalPosition = new Vect3(17, 130, 39.75); // goal is 38.75 inches tall (not including top section)
    private final Vect3 redGoalPosition = new Vect3(128, 134, 39.75);
    private final Vect3 farBlueGoalPosition = new Vect3(0, 144, 39.75);
    private final Vect3 farRedGoalPosition = new Vect3(128, 130, 39.75);
    private final Vect3 blueDistancePosition = new Vect3(12, 132, 39.75);
    private final Vect3 redDistancePosition = new Vect3(132, 132, 39.75);
    private final Vect3 shooterBotPose = new Vect3(-1.33562992, -1.7511440945, 0);
    // every 6 inches
    private final double[] rpmMap = {1, 2, 3};
    private final boolean isBlue;
    private final Vect2 goalPos;
    private final Drivetrain drivetrain;
    private final int FAR_SHOOTING_DIST = 115;
    private final ShooterConfig shooterConfig;
    private float DEGREE_OFFSET = 180f;
    // Cached values updated in periodic()
    private Vect2 cachedShooterPosition;
    private Vect2 cachedCorrectedGoalPosition;
    private Vect2 cachedCorrectedDistancePosition;
    private double cachedDistanceFromGoal;
    private double cachedTurretYawRadians;
    private double cachedRobotYawRadians;
    private double cachedHoodAngle;
    private double cachedShooterRPM;

    public Aimer(Drivetrain drivetrain, boolean isBlue) {
        this.shooterConfig = isBlue ? new BlueShooterConfig() : new RedShooterConfig();
        this.isBlue = isBlue;
        this.drivetrain = drivetrain;
        this.goalPos = this.isBlue ? this.blueDistancePosition.getVect2() : this.redDistancePosition.getVect2();
    }

    /**
     *
     * This function aims and finds the launch parameters
     *
     * @return LaunchParams (RPM, rotation angle in radians)
     */
    public LaunchParams aimTurret() {
        Vect2 robotVect2 = drivetrain.getPosition().getVect2();
        double radius = Vect2.getDistance(goalPos, robotVect2);
        long index = Math.round(radius / 6) - 1;
//        double rpm = rpmMap[(int) index];
        double rpm = 20;
        return new LaunchParams(rpm, getTurretYawToGoal(true));
    }

    /**
     * Computes the actual shooter position on the field by accounting for the turret offset
     *
     * @return Vect2 position of the shooter in field coordinates
     */
    private Vect2 computeShooterPosition() {
        Position robotPos = drivetrain.getPosition();
        double heading = robotPos.getHeadingRadians();

        // Rotate the shooter offset by the robot's heading
        double rotatedX = shooterBotPose.getX() * Math.cos(heading) - shooterBotPose.getY() * Math.sin(heading);
        double rotatedY = shooterBotPose.getX() * Math.sin(heading) + shooterBotPose.getY() * Math.cos(heading);

        // Add rotated offset to robot position
        return new Vect2(robotPos.getX() + rotatedX, robotPos.getY() + rotatedY);
    }

    public void periodic() {
        // Cache all computed values
        cachedShooterPosition = computeShooterPosition();
        cachedCorrectedGoalPosition = computeGoalPosition(drivetrain);
        cachedCorrectedDistancePosition = computeDistancePosition();
        cachedDistanceFromGoal = computeDistanceFromGoal();
        cachedRobotYawRadians = computeRobotYawToGoal(true);
        cachedTurretYawRadians = computeTurretYawToGoal(true);
        cachedHoodAngle = computeHoodAngleByDistance();
        cachedShooterRPM = computeShooterRPMByDistance();
    }

    /**
     * Computes a velocity-compensated position for a given target
     *
     * @param targetPos The target position to compensate
     * @return Vect2 velocity-compensated position
     */
    private Vect2 computeVelocityCompensatedPosition(Vect2 targetPos) {
        Vect2 shooterPos = computeShooterPosition();
        Position robotVel = drivetrain.getVelocity();

        double distance = Vect2.getDistance(shooterPos, targetPos);
        double timeOfFlight = shooterConfig.getTimeOfFlight(distance);
        Vect2 correctedPosition = targetPos;

        for (int i = 0; i < 20; i++) {
            correctedPosition = new Vect2(
                targetPos.getX() - robotVel.getX() * timeOfFlight,
                targetPos.getY() - robotVel.getY() * timeOfFlight
            );

            distance = Vect2.getDistance(shooterPos, correctedPosition);
            timeOfFlight = shooterConfig.getTimeOfFlight(distance);
        }

        return correctedPosition;
    }

    private Vect2 computeGoalPosition(Drivetrain drivetrain) {
        Vect2 robotPos = computeShooterPosition();

        Vect3 goalPos = this.isBlue ? this.blueGoalPosition : this.redGoalPosition;
        if (robotPos.getY() < FAR_GOAL_Y_THRESHOLD) {
            goalPos = this.isBlue ? this.farBlueGoalPosition : this.farRedGoalPosition;
        }

        return computeVelocityCompensatedPosition(goalPos.getVect2());
    }

    private Vect2 computeDistancePosition() {
        Vect3 distancePos = this.isBlue ? this.blueDistancePosition : this.redDistancePosition;
        return computeVelocityCompensatedPosition(distancePos.getVect2());
    }

    /**
     * Computes the distance from the shooter to the velocity-compensated distance position
     *
     * @return double Distance from the shooter to the goal
     */
    private double computeDistanceFromGoal() {
        return Vect2.getDistance(computeShooterPosition(), computeDistancePosition());
    }

    /**
     * Returns the cached distance from the shooter to the goal
     *
     * @return double Distance from the shooter to the goal
     */
    public double getDistanceFromGoal() {
        return cachedDistanceFromGoal;
    }

    /**
     * Returns the cached shooter position on the field
     *
     * @return Vect2 position of the shooter in field coordinates
     */
    public Vect2 getShooterPosition() {
        return cachedShooterPosition;
    }

    /**
     * Returns the cached corrected goal position (with velocity compensation)
     *
     * @return Vect2 corrected goal position
     */
    public Vect2 getCorrectedGoalPosition() {
        return cachedCorrectedGoalPosition;
    }

    /**
     * Returns the cached corrected distance position (with velocity compensation)
     *
     * @return Vect2 corrected distance position
     */
    public Vect2 getCorrectedDistancePosition() {
        return cachedCorrectedDistancePosition;
    }

    /**
     * Computes the yaw needed for the robot to rotate towards the goal
     *
     * @return double (the angle needed to rotate towards the goal)
     */
    private double computeRobotYawToGoal(boolean inRadians) {
        Position robotPos = drivetrain.getPosition();
        Vect2 shooterPos = computeShooterPosition();
        Vect2 goalPos = computeGoalPosition(drivetrain);
        double headingRadians = robotPos.getHeadingRadians();
        double totalRadians = Math.atan2(goalPos.getY() - shooterPos.getY(), goalPos.getX() - shooterPos.getX());

        double yaw = totalRadians - headingRadians;
        return (inRadians ? yaw : Math.toDegrees(yaw));
    }

    /**
     * Returns the cached yaw needed for the robot to rotate towards the goal
     *
     * @param inRadians If the angle should be in radians
     * @return double (the angle needed to rotate towards the goal)
     */
    public double getRobotYawToGoal(boolean inRadians) {
        return inRadians ? cachedRobotYawRadians : Math.toDegrees(cachedRobotYawRadians);
    }

    /**
     * Computes the yaw needed for the turret to rotate towards the goal
     *
     * @param inRadians If the angle used will be in radians
     * @return Yaw needed for the turret to rotate towards the goal
     */
    private double computeTurretYawToGoal(boolean inRadians) {
        double angleOffset = inRadians ? Math.toRadians(DEGREE_OFFSET) : DEGREE_OFFSET;
        double robotYaw = computeRobotYawToGoal(inRadians);
        return robotYaw + angleOffset;
    }

    /**
     * Returns the cached yaw needed for the turret to rotate towards the goal
     *
     * @param inRadians If the angle should be in radians
     * @return Yaw needed for the turret to rotate towards the goal
     */
    public double getTurretYawToGoal(boolean inRadians) {
        return inRadians ? cachedTurretYawRadians : Math.toDegrees(cachedTurretYawRadians);
    }

    /**
     * Returns the turret yaw needed to rotate to a specific point on the field
     *
     * @param point     Vect2
     * @param inRadians boolean
     * @return The yaw needed for the turret to face the inputted point
     */
    public double getTurretYawToPoint(Vect2 point, boolean inRadians) {
        double angleOffset = inRadians ? Math.toRadians(DEGREE_OFFSET) : DEGREE_OFFSET;
        return (getRobotYawToPoint(point, inRadians) + angleOffset);
    }

    /**
     * Returns the robot yaw needed to rotate to a specific point on the field
     * Note: This method computes in real-time as it depends on the input point
     *
     * @param point     Vect2
     * @param inRadians boolean
     * @return The yaw needed for the robot to face the inputted point
     */
    public double getRobotYawToPoint(Vect2 point, boolean inRadians) {
        Position robotPos = drivetrain.getPosition();
        Vect2 shooterPos = cachedShooterPosition != null ? cachedShooterPosition : computeShooterPosition();
        double headingRadians = robotPos.getHeadingRadians();
        double totalRadians = Math.atan2(point.getY() - shooterPos.getY(), point.getX() - shooterPos.getX());

        double yaw = totalRadians - headingRadians;
        return (inRadians ? yaw : yaw * (180 / Math.PI));
    }

    /**
     * Computes the hood angle needed to make the ball into the goal from the robot's position
     *
     * @return double angle
     */
    private double computeHoodAngleByDistance() {
        return shooterConfig.getHoodAngle(computeDistanceFromGoal());
    }

    /**
     * Returns the cached hood angle needed to make the ball into the goal from the robot's position
     *
     * @return double angle
     */
    public double getHoodAngleByDistance() {
        return cachedHoodAngle;
    }

    /**
     * Computes the shooter RPM needed to make the ball into the goal from the robot's position
     *
     * @return double RPM
     */
    private double computeShooterRPMByDistance() {
        return shooterConfig.getShooterRPM(computeDistanceFromGoal());
    }

    /**
     * Returns the cached shooter RPM needed to make the ball into the goal from the robot's position
     *
     * @return double RPM
     */
    public double getShooterRPMByDistance() {
        return cachedShooterRPM;
    }

    public void changeOffset(double amount) {
        DEGREE_OFFSET += amount;
    }

    public Command changeOffsetCmd(double amount) {
        return new InstantCommand(() -> {
            changeOffset(amount);
        });
    }

}
