package org.firstinspires.ftc.teamcode.util.detectors;

import org.firstinspires.ftc.teamcode.util.Position;
import org.firstinspires.ftc.teamcode.util.Vect2;

import java.util.function.Supplier;

public class LaunchzoneDetector {

    private Vect2[] upperLaunchzone = {
        new Vect2(0, 144),
        new Vect2(72, 72),
        new Vect2(144, 144)
    };
    private final double upperLaunchzoneArea = getArea(upperLaunchzone);


    private Vect2[] lowerLaunchzone = {
        new Vect2(50, 0),
        new Vect2(72, 23),
        new Vect2(94, 0)
    };
    private final double lowerLaunchzoneArea = getArea(lowerLaunchzone);

    private Vect2[] robotWheelPositions = {
        new Vect2(5,5),
        new Vect2(5, -5),
        new Vect2(-5, -5),
        new Vect2(-5, 5)
    };

    private Supplier<Position> drivetrainPosition;
    public LaunchzoneDetector(Supplier<Position> drivetrainPosition) {
        this.drivetrainPosition = drivetrainPosition;
    }

    protected double getArea(Vect2[] points) {
        double area = 0;

        Vect2 p1 = points[0];
        Vect2 p2 = points[1];
        Vect2 p3 = points[2];

        return 0.5 * (Math.abs(p1.getX() * (p2.getY() - p3.getY())
            + p2.getX() * (p3.getY() - p1.getY())
            + p3.getX() * (p1.getY() - p2.getY())));
    }

    protected Vect2[][] getSubTriangles(Vect2 point, Vect2[] triangle) {
        Vect2[][] subTriangles = new Vect2[3][3];

        subTriangles[0][0] = triangle[0];
        subTriangles[0][1] = triangle[1];
        subTriangles[0][2] = point;

        subTriangles[1][0] = triangle[1];
        subTriangles[1][1] = triangle[2];
        subTriangles[1][2] = point;


        subTriangles[2][0] = triangle[2];
        subTriangles[2][1] = triangle[0];
        subTriangles[2][2] = point;


        return subTriangles;

    }

    private boolean compare(double a, double b, double tolerance) {

        return Math.abs(a - b) < tolerance;

    }

    protected boolean pointInTriangle(Vect2 point, Vect2[] triangle) {
        Vect2[][] upperSubTriangles = getSubTriangles(point, upperLaunchzone);
        double upperArea = 0;

        for(int i = 0; i < 3; i++) {
            upperArea += getArea(upperSubTriangles[i]);
        }

        Vect2[][] lowerSubTriangles = getSubTriangles(point, lowerLaunchzone);
        double lowerArea = 0;

        for(int i = 0; i < 3; i++) {
            lowerArea += getArea(lowerSubTriangles[i]);
        }

        return compare(upperArea, upperLaunchzoneArea, 1) || compare(lowerArea, lowerLaunchzoneArea, 1);
    }

    public boolean inLaunchZone() {
        Position pos = drivetrainPosition.get();
        Vect2 robotFieldPos = new Vect2(pos.getX(), pos.getY());

        Vect2[] robotWheelFieldPos = new Vect2[4];

        for(int i = 0; i < 4; i++) {
            robotWheelFieldPos[i] = Vect2.rotate(robotWheelPositions[i], pos.getHeadingRadians()).add(robotFieldPos);
        }

        for(int i = 0; i < 4; i++) {
            if(pointInTriangle(robotWheelFieldPos[i], upperLaunchzone)) {
                return true;
            }
        }

        return false;
    }



}
