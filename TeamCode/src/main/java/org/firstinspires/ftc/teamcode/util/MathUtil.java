package org.firstinspires.ftc.teamcode.util;

import org.firstinspires.ftc.teamcode.util.Vect2;

public class MathUtil {
    // returns new index with clockwise rotation
    public static int modPlusOne(int indexerSlot) {
        if (indexerSlot == 2) {
            indexerSlot = 0;
        } else {
            indexerSlot++;
        }
        return indexerSlot;
    }
    // returns new index with counter-clockwise rotation
    public static int modMinusOne(int indexerSlot) {
        if (indexerSlot == 0) {
            indexerSlot = 2;
        } else {
            indexerSlot--;
        }
        return indexerSlot;
    }

    double bigTriArea = 5184;

    public static double triangleArea(Vect2 a, Vect2 b, Vect2 c){

        return 0.5*Math.abs(
                a.getX()*(b.getY()-c.getY())
                +b.getX()*(c.getY()-a.getY())
                +c.getX()*(a.getY()-b.getY())
        );

    }


    public static boolean inTriangle(Vect2 a, Vect2 b, Vect2 c, Vect2 robotPos, double triArea ){
        double totalArea = triangleArea(a, b, robotPos) + triangleArea(b,c, robotPos)+ triangleArea(c,a, robotPos);
        double displacement = Math.abs(triArea-totalArea);

        return displacement<0.01;
    }

    /**
     * Returns value clamped between low and high boundaries.
     *
     * @param value Value to clamp.
     * @param low The lower boundary to which to clamp value.
     * @param high The higher boundary to which to clamp value.
     * @return The clamped value.
     */
    public static int clamp(int value, int low, int high) {
        return Math.max(low, Math.min(value, high));
    }

    /**
     * Returns value clamped between low and high boundaries.
     *
     * @param value Value to clamp.
     * @param low The lower boundary to which to clamp value.
     * @param high The higher boundary to which to clamp value.
     * @return The clamped value.
     */
    public static double clamp(double value, double low, double high) {
        return Math.max(low, Math.min(value, high));
    }

    /**
     * Perform linear interpolation between two values.
     *
     * @param startValue The value to start at.
     * @param endValue The value to end at.
     * @param t How far between the two values to interpolate. This is clamped to [0, 1].
     * @return The interpolated value.
     */
    public static double interpolate(double startValue, double endValue, double t) {
        return startValue + (endValue - startValue) * MathUtil.clamp(t, 0, 1);
    }

    /**
     * Return where within interpolation range [0, 1] q is between startValue and endValue.
     *
     * @param startValue Lower part of interpolation range.
     * @param endValue Upper part of interpolation range.
     * @param q Query.
     * @return Interpolant in range [0, 1].
     */
    public static double inverseInterpolate(double startValue, double endValue, double q) {
        double totalRange = endValue - startValue;
        if (totalRange <= 0) {
            return 0.0;
        }
        double queryToStart = q - startValue;
        if (queryToStart <= 0) {
            return 0.0;
        }
        return queryToStart / totalRange;
    }





}
