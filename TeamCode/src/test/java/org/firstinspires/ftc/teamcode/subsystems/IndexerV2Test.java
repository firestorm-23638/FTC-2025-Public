package org.firstinspires.ftc.teamcode.subsystems;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.Config;
import org.firstinspires.ftc.teamcode.util.Patterns;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class IndexerV2Test {
    private IndexerV2 indexer;
    private Intake intake;
    private DcMotorEx indexerMotor;
    private HardwareMap hardwareMap;
    private Telemetry telemetry;

    @BeforeEach
    public void setup() {
        hardwareMap = mock(HardwareMap.class);
        indexerMotor = mock(DcMotorEx.class);
        telemetry = mock(Telemetry.class);
        intake = mock(Intake.class);

        // Setup hardware map to return our mocked motor
        when(hardwareMap.get(DcMotorEx.class, "indexerMotor")).thenReturn(indexerMotor);

        indexer = new IndexerV2(hardwareMap, intake, telemetry);
    }

    @Test
    public void testRotate120CounterClockwise() {
        double initialTarget = indexer.getTargetPosition();

        indexer.rotate120(true); // ccw

        assertEquals(initialTarget + IndexerV2.encoderResolution120, indexer.getTargetPosition(), 0.01);
        assertEquals(1, indexer.getIntakeIndex()); // slot should go from 0 to 1 (modPlusOne)
    }

    @Test
    public void testRotate120Clockwise() {
        double initialTarget = indexer.getTargetPosition();

        indexer.rotate120(false); // cw

        assertEquals(initialTarget - IndexerV2.encoderResolution120, indexer.getTargetPosition(), 0.01);
        assertEquals(2, indexer.getIntakeIndex()); // slot should wrap from 0 to 2 (modMinusOne)
    }

    @Test
    public void testRotate120MultipleRotations() {
        indexer.rotate120(true); // ccw -> slot 1
        indexer.rotate120(true); // ccw -> slot 2
        indexer.rotate120(true); // ccw -> slot 0 (wrap)

        assertEquals(0, indexer.getIntakeIndex());
    }

    @Test
    public void testPrepareToShootWithOrder() {
        double initialTarget = indexer.getTargetPosition();

        indexer.prepareToShoot(true);

        double expectedTarget = initialTarget + IndexerV2.encoderResolution240 + 21; // LIFT_POSITION = 21
        assertEquals(expectedTarget, indexer.getTargetPosition(), 0.01);
    }

    @Test
    public void testPrepareToShootWithoutOrder() {
        double initialTarget = indexer.getTargetPosition();

        indexer.prepareToShoot(false);

        double expectedTarget = initialTarget + 21; // LIFT_POSITION = 21
        assertEquals(expectedTarget, indexer.getTargetPosition(), 0.01);
    }

    @Test
    public void testPrepareToIntakeWithOrder() {
        double initialTarget = indexer.getTargetPosition();

        indexer.prepareToIntake(true);

        double expectedTarget = initialTarget - (IndexerV2.encoderResolution240 + 21);
        assertEquals(expectedTarget, indexer.getTargetPosition(), 0.01);
    }

    @Test
    public void testPrepareToIntakeWithoutOrder() {
        double initialTarget = indexer.getTargetPosition();

        indexer.prepareToIntake(false);

        double expectedTarget = initialTarget - 21;
        assertEquals(expectedTarget, indexer.getTargetPosition(), 0.01);
    }

    @Test
    public void testRotateToShoot() {
        double initialTarget = indexer.getTargetPosition();

        indexer.rotateToShoot();

        double expectedTarget = initialTarget + IndexerV2.encoderResolution + IndexerV2.encoderResolution120;
        assertEquals(expectedTarget, indexer.getTargetPosition(), 0.01);
        assertEquals(1, indexer.getIntakeIndex()); // slot goes from 0 to 1 (modPlusOne)
    }

    @Test
    public void testSetSlotColors() {
        indexer.setSlotColors("PGP");

        // Verify colors were set by using getBestStartingLocation
        // which internally checks slot states
        Config.CURRENT_PATTERN = Patterns.PGP;
        assertEquals(0, indexer.getBestStartingLocation());
    }

    @Test
    public void testSetCurrentSlotColor() {
        // Set current slot to green
        indexer.setCurrentSlotColor('G');

        // Verify by checking that slot is not empty
        assertFalse(indexer.isCurrentSlotEmpty());

        // Set to purple
        indexer.setCurrentSlotColor('P');

        // Still not empty
        assertFalse(indexer.isCurrentSlotEmpty());
    }

    @Test
    public void testGetStateLetterGreen() {
        assertEquals('G', indexer.getStateLetter(Indexer.SlotState.GREEN));
    }

    @Test
    public void testGetStateLetterPurple() {
        assertEquals('P', indexer.getStateLetter(Indexer.SlotState.PURPLE));
    }

    @Test
    public void testGetStateLetterEmpty() {
        assertEquals('E', indexer.getStateLetter(Indexer.SlotState.EMPTY));
    }

    @Test
    public void testGetBestStartingLocationPGP() {
        Config.CURRENT_PATTERN = Patterns.PGP;
        indexer.setSlotColors("PGP");

        int bestSlot = indexer.getBestStartingLocation();

        assertEquals(0, bestSlot);
    }

    @Test
    public void testGetBestStartingLocationGPP() {
        Config.CURRENT_PATTERN = Patterns.GPP;
        indexer.setSlotColors("GPP");

        int bestSlot = indexer.getBestStartingLocation();

        assertEquals(0, bestSlot);
    }

    @Test
    public void testGetBestStartingLocationOffset() {
        Config.CURRENT_PATTERN = Patterns.PGP;
        // For pattern PGP to start at slot 1:
        // slot[1]=P, slot[2]=G, slot[0]=P (wrapping)
        // So array is [P, P, G]
        indexer.setSlotColors("PPG");

        int bestSlot = indexer.getBestStartingLocation();

        assertEquals(1, bestSlot);
    }

    @Test
    public void testMoveToSlotForward() {
        double initialTarget = indexer.getTargetPosition();

        indexer.moveToSlot(2); // From slot 0 to slot 2

        assertEquals(2, indexer.getIntakeIndex());
        // Special case: slot 0 -> slot 2 uses indexDelta = -1
        // Calls rotate120(false) once, which subtracts encoderResolution120
        assertEquals(initialTarget - IndexerV2.encoderResolution120, indexer.getTargetPosition(), 0.01);
    }

    @Test
    public void testMoveToSlotBackward() {
        indexer.moveToSlot(2); // Move to slot 2 first
        double targetAtSlot2 = indexer.getTargetPosition();

        indexer.moveToSlot(0); // From slot 2 to slot 0

        assertEquals(0, indexer.getIntakeIndex());
        // Special case: slot 2 -> slot 0 uses indexDelta = 1
        // Calls rotate120(true) once, which adds encoderResolution120
        assertEquals(targetAtSlot2 + IndexerV2.encoderResolution120, indexer.getTargetPosition(), 0.01);
    }

    @Test
    public void testMoveToSlotNormalForward() {
        double initialTarget = indexer.getTargetPosition();

        indexer.moveToSlot(1); // From slot 0 to slot 1

        assertEquals(1, indexer.getIntakeIndex());
        // Normal case: indexDelta = 1, calls rotate120(true) once
        assertEquals(initialTarget + IndexerV2.encoderResolution120, indexer.getTargetPosition(), 0.01);
    }

    @Test
    public void testMoveToSlotSame() {
        double initialTarget = indexer.getTargetPosition();

        indexer.moveToSlot(0); // Already at slot 0

        assertEquals(0, indexer.getIntakeIndex());
        assertEquals(initialTarget, indexer.getTargetPosition(), 0.01);
    }

    @Test
    public void testMoveToSlotInvalidHigh() {
        assertThrows(IllegalArgumentException.class, () -> {
            indexer.moveToSlot(3);
        });
    }

    @Test
    public void testMoveToSlotInvalidLow() {
        assertThrows(IllegalArgumentException.class, () -> {
            indexer.moveToSlot(-1);
        });
    }

    @Test
    public void testIsFullWhenEmpty() {
        // Slots now start as EMPTY (bug fixed)
        assertFalse(indexer.isFull());
    }

    @Test
    public void testIsFullWhenPartiallyFilled() {
        indexer.setSlotColors("PGE"); // P=Purple, G=Green, E=Empty

        // Slot 2 is empty, so isFull() returns false
        assertFalse(indexer.isFull());
    }

    @Test
    public void testIsFullWhenAllFilled() {
        indexer.setSlotColors("PGP");

        assertTrue(indexer.isFull());
    }

    @Test
    public void testIsCurrentSlotEmpty() {
        // Slots now start as EMPTY (bug fixed)
        assertTrue(indexer.isCurrentSlotEmpty());

        indexer.setCurrentSlotColor('G');
        assertFalse(indexer.isCurrentSlotEmpty());
    }

    @Test
    public void testSlotsStartEmpty() {
        // Verify bug fix: slots should start as EMPTY, not null
        assertTrue(indexer.isCurrentSlotEmpty());

        // Check all slots
        indexer.moveToSlot(0);
        assertTrue(indexer.isCurrentSlotEmpty());

        indexer.moveToSlot(1);
        assertTrue(indexer.isCurrentSlotEmpty());

        indexer.moveToSlot(2);
        assertTrue(indexer.isCurrentSlotEmpty());
    }

    @Test
    public void testSetMaxPower() {
        indexer.setMaxPower(0.5);

        // Can't directly test maxPower as it's private, but we can verify no exceptions thrown
        // The actual effect would be tested in integration tests
    }

    @Test
    public void testGetCurrentPosition() {
        when(indexerMotor.getCurrentPosition()).thenReturn(100);

        indexer.periodic(); // Update current position

        assertEquals(-100, indexer.getCurrentPosition(), 0.01); // encoderDirection = -1
    }

    @Test
    public void testGetTargetPosition() {
        double initialTarget = indexer.getTargetPosition();

        indexer.rotate120(true);

        assertEquals(initialTarget + IndexerV2.encoderResolution120, indexer.getTargetPosition(), 0.01);
    }

    @Test
    public void testGetIntakeIndex() {
        assertEquals(0, indexer.getIntakeIndex());

        indexer.rotate120(true); // ccw -> modPlusOne
        assertEquals(1, indexer.getIntakeIndex());

        indexer.rotate120(true); // ccw -> modPlusOne
        assertEquals(2, indexer.getIntakeIndex());

        indexer.rotate120(true); // ccw -> modPlusOne (wrap to 0)
        assertEquals(0, indexer.getIntakeIndex());
    }

    @Test
    public void testIntakeThenFindBestStartingLocation() {
        assertEquals(0, indexer.getIntakeIndex()); // P

        indexer.rotate120(false);
        assertEquals(2, indexer.getIntakeIndex()); // P
        assertEquals(-IndexerV2.encoderResolution120, indexer.getTargetPosition());

        indexer.rotate120(false);
        assertEquals(1, indexer.getIntakeIndex()); // G
        assertEquals(-IndexerV2.encoderResolution240, indexer.getTargetPosition());

        indexer.rotate120(false);
        assertEquals(0, indexer.getIntakeIndex());
        assertEquals(-IndexerV2.encoderResolution, indexer.getTargetPosition(), 0.01);

        indexer.setSlotColors("PGP");
        Config.CURRENT_PATTERN = Patterns.GPP;
        assertEquals(1, indexer.getBestStartingLocation());

        indexer.goToSlotCmd(1).initialize();
        assertEquals(1, indexer.getIntakeIndex());
        assertEquals(-IndexerV2.encoderResolution240, indexer.getTargetPosition(), 0.01);
    }
}
