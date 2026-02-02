package org.firstinspires.ftc.teamcode.util.shooter;

import org.firstinspires.ftc.teamcode.util.InterpolatingDoubleTreeMap;

public class BlueShooterConfig extends ShooterConfig {
    private InterpolatingDoubleTreeMap hoodAngles;
    private InterpolatingDoubleTreeMap shooterRPMs;

    public BlueShooterConfig() {
        super();
        hoodAngles = new InterpolatingDoubleTreeMap();
        hoodAngles.put(0.0, 34.0);
        hoodAngles.put(36.0, 34.0);
        hoodAngles.put(48.0, 38.0);
        hoodAngles.put(54.0, 40.0);
        hoodAngles.put(60.0, 41.0);
        hoodAngles.put(72.0, 42.0);
        hoodAngles.put(84.0, 45.0);
        hoodAngles.put(96.0, 42.0);
        hoodAngles.put(108.0, 42.0);
        hoodAngles.put(114.5, 43.0);
        hoodAngles.put(120.0, 43.0);
        hoodAngles.put(142.0, 43.0);
        hoodAngles.put(250.0, 43.0);

        shooterRPMs = new InterpolatingDoubleTreeMap();
        shooterRPMs.put(0.0, 1850.0);
        shooterRPMs.put(36.0, 1850.0);
        shooterRPMs.put(48.0, 1900.0);
        shooterRPMs.put(54.0, 1950.0);
        shooterRPMs.put(60.0, 1975.0);
        shooterRPMs.put(72.0, 2025.0);
        shooterRPMs.put(84.0, 2175.0);
        shooterRPMs.put(96.0, 2275.0);
        shooterRPMs.put(108.0, 2375.0);
        shooterRPMs.put(114.5, 2575.0);
        shooterRPMs.put(120.0, 2650.0);
        shooterRPMs.put(142.0, 2675.0);
        shooterRPMs.put(250.0, 2675.0);
    }

    @Override
    public double getHoodAngle(double distance) {
        return hoodAngles.get(distance);
    }

    @Override
    public double getShooterRPM(double distance) {
        return shooterRPMs.get(distance);
    }
}
