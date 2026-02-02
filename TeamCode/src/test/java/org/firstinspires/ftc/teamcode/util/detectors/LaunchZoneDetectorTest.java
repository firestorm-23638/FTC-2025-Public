package org.firstinspires.ftc.teamcode.util.detectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.firstinspires.ftc.teamcode.util.Position;
import org.firstinspires.ftc.teamcode.util.Vect2;
import org.junit.jupiter.api.Test;

public class LaunchZoneDetectorTest {

    @Test
    public void testAreaCalculation() {
        LaunchzoneDetector detector = new LaunchzoneDetector(null);

        double area = detector.getArea(new Vect2[]{
            new Vect2(0, 144),
            new Vect2(72, 72),
            new Vect2(144, 144)
        });

        assertEquals(5184, area);
    }


    @Test
    public void whenRobotInUpperZone_ExpectsTrue() {
        LaunchzoneDetector detector = new LaunchzoneDetector(() -> new Position(72, 100, 0));

        assertTrue(detector.inLaunchZone());
    }

    @Test
    public void whenRobotInLowerZone_ExpectsTrue() {
        LaunchzoneDetector detector = new LaunchzoneDetector(() -> new Position(72, 0, 0));

        assertTrue(detector.inLaunchZone());

    }

    @Test
    public void whenRobotNotInZone_ExpectsFalse() {
        LaunchzoneDetector detector = new LaunchzoneDetector(() -> new Position(72, 64, 0));

        assertFalse(detector.inLaunchZone());


    }
}
