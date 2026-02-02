package org.firstinspires.ftc.teamcode.util.shooter;

import org.firstinspires.ftc.teamcode.util.InterpolatingDoubleTreeMap;

public abstract class ShooterConfig {
    protected InterpolatingDoubleTreeMap timeOfFlight;
    double spinTime = 0.1;

    protected ShooterConfig() {
        timeOfFlight = new InterpolatingDoubleTreeMap();
        timeOfFlight.put(0.0, 0.25+spinTime);
        timeOfFlight.put(36.0, 0.4+spinTime);
        timeOfFlight.put(48.0, 0.44+spinTime);
        timeOfFlight.put(54.0, 0.5+spinTime);
        timeOfFlight.put(60.0, 0.5+spinTime);
        timeOfFlight.put(72.0, 0.7+spinTime);
        timeOfFlight.put(84.0, 0.65+spinTime);
        timeOfFlight.put(96.0, 0.75+spinTime);
        timeOfFlight.put(108.0, 0.85+spinTime);
        timeOfFlight.put(114.5, 0.85+spinTime);
        timeOfFlight.put(120.0, 0.85+spinTime);
        timeOfFlight.put(142.0, 0.85+spinTime);
        timeOfFlight.put(250.0, 0.85+spinTime);
    }

    public abstract double getHoodAngle(double distance);
    public abstract double getShooterRPM(double distance);

    public double getTimeOfFlight(double distance) {
        return timeOfFlight.get(distance);
    }


}
