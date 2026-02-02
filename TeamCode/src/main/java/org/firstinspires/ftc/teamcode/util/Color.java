package org.firstinspires.ftc.teamcode.util;

public enum Color {
    WHITE(1),
    BLACK(0),
    LAVA(0.2983),
    GOLD(0.3233),
    KINDA_YELLOW(0.35),
    LIGHT_GREEN(.4),
    TEAL(0.5239),

    BRIGHT_GREEN(0.5);

    private final double colorVal;

    Color(double colorVal){
        this.colorVal = colorVal;
    }

    public double getColorVal() {
        return this.colorVal;
    }
}