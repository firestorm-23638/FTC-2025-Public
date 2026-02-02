package org.firstinspires.ftc.teamcode.util;

/**
 * Utility to find optimal shooter offset values for the Aimer class.
 *
 * This searches for offset values that minimize the maximum error across
 * multiple test cases, ensuring balanced accuracy for all positions.
 *
 * Run with: ./gradlew :TeamCode:test --tests "org.firstinspires.ftc.teamcode.util.ShooterOffsetOptimizer"
 */
public class ShooterOffsetOptimizer {

    static double convertToNormal(double angle) {
        angle %= 360;
        if (angle < 0) angle += 360;
        return angle;
    }

    public static void main(String[] args) {
        // Goal positions from Aimer.java
        double redGoalX = 128, redGoalY = 130;
        double blueGoalX = 17, blueGoalY = 130;

        // Test cases: {robotX, robotY, heading, goalX, goalY, expectedTransform}
        double[][] testCases = {
            {99.533, 98.933, 225, redGoalX, redGoalY, 48},              // Red test 1
            {29, 129, 315, blueGoalX, blueGoalY, 170},                  // Blue test
            {94.65714285714287, 134.343, 0, redGoalX, redGoalY, 353}    // Red test 2
        };

        double bestX = 0, bestY = 0;
        double bestMaxError = Double.MAX_VALUE;

        // Search parameters
        double minX = 0, maxX = 4;
        double minY = -1, maxY = 2;
        double step = 0.01;

        // Minimize the MAXIMUM error (instead of sum) for balanced results
        for (double ox = minX; ox <= maxX; ox += step) {
            for (double oy = minY; oy <= maxY; oy += step) {
                double maxError = 0;

                for (double[] tc : testCases) {
                    double yaw = calcYaw(tc[0], tc[1], tc[2], tc[3], tc[4], ox, oy);
                    double transform = convertToNormal(yaw - 180 + tc[2]);
                    double error = Math.abs(transform - tc[5]);
                    if (error > maxError) maxError = error;
                }

                if (maxError < bestMaxError) {
                    bestMaxError = maxError;
                    bestX = ox;
                    bestY = oy;
                }
            }
        }

        System.out.printf("Balanced optimal offset: (%.2f, %.2f)%n", bestX, bestY);
        System.out.printf("Maximum error: %.4f°%n%n", bestMaxError);

        String[] names = {"Red test 1 (225°)", "Blue test (315°)", "Red test 2 (0°)"};
        System.out.println("Results with balanced optimal offset:");
        for (int i = 0; i < testCases.length; i++) {
            double[] tc = testCases[i];
            double yaw = calcYaw(tc[0], tc[1], tc[2], tc[3], tc[4], bestX, bestY);
            double transform = convertToNormal(yaw - 180 + tc[2]);
            System.out.printf("  %s: %.4f° (expected %.0f°, error %.4f°)%n",
                names[i], transform, tc[5], Math.abs(transform - tc[5]));
        }

        // Compare with current offset
        double currentX = 2.75, currentY = 0.5;
        System.out.printf("%nComparison with current offset (%.2f, %.2f):%n", currentX, currentY);
        for (int i = 0; i < testCases.length; i++) {
            double[] tc = testCases[i];
            double yaw = calcYaw(tc[0], tc[1], tc[2], tc[3], tc[4], currentX, currentY);
            double transform = convertToNormal(yaw - 180 + tc[2]);
            System.out.printf("  %s: %.4f° (expected %.0f°, error %.4f°)%n",
                names[i], transform, tc[5], Math.abs(transform - tc[5]));
        }
    }

    /**
     * Calculates turret yaw for a given robot position, heading, goal, and offset.
     * This mirrors the calculation in Aimer.java.
     */
    static double calcYaw(double robotX, double robotY, double headingDeg,
                          double goalX, double goalY, double offsetX, double offsetY) {
        double heading = Math.toRadians(headingDeg);

        // Rotate offset by robot heading (CCW rotation)
        double rotX = offsetX * Math.cos(heading) - offsetY * Math.sin(heading);
        double rotY = offsetX * Math.sin(heading) + offsetY * Math.cos(heading);

        // Turret position in field coordinates
        double turretX = robotX + rotX;
        double turretY = robotY + rotY;

        // Field angle from turret to goal
        double fieldAngle = Math.toDegrees(Math.atan2(goalY - turretY, goalX - turretX));

        // Convert to robot-relative, then add DEGREE_OFFSET (180)
        double robotYaw = fieldAngle - headingDeg;
        double turretYaw = robotYaw + 180;

        return turretYaw;
    }
}
