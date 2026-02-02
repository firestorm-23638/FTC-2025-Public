package org.firstinspires.ftc.teamcode.util.detectors;

import org.firstinspires.ftc.teamcode.util.Debouncer;
import org.junit.Test;

import static org.junit.Assert.*;

public class DebouncerTest {

    private static void sleepMs(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            fail("Test interrupted");
        }
    }

    /**
     * This test demonstrates the startup bug in the current implementation:
     * lastTimeNotInDesiredMS starts at 0, so the first update(true) returns true immediately.
     *
     * With correct debounce behavior, the FIRST update(true) should be false,
     * and only become true after desiredTimeMS of continuous true.
     */
    @Test
    public void startup_shouldNotImmediatelyReturnDesiredState() {
        Debouncer d = new Debouncer(120, true);

        boolean out = d.update(true);

        // Expected: false (has not been true for 120ms yet)
        // Current code: returns true immediately -> this test FAILS (reveals bug)
        assertFalse(out);
    }

    @Test
    public void returnsDesiredStateOnlyAfterStableForLongEnough() {
        int desiredTimeMs = 200;
        Debouncer d = new Debouncer(desiredTimeMs, true);

        // Force it into "not desired" first so lastTimeNotInDesiredMS is set to now
        assertFalse(d.update(false));

        // Switch to desired state, but not long enough yet
        assertFalse(d.update(true));
        sleepMs(50);
        assertFalse(d.update(true)); // still < 200ms

        // Now wait long enough and verify it flips to desiredState
        sleepMs(200);
        assertTrue(d.update(true));  // should be >= 200ms stable true now
    }
}
