package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.util.Color;

public class LED extends SubsystemBase {
    private Servo led;
    private Color activeColor = Color.BLACK;
    public LED(HardwareMap hw) {
        this.led = hw.get(Servo.class, "LEDIndicator");
    }

    public void setColor(Color color) {
        led.setPosition(color.getColorVal());
    }

    public Color getColor() {
        return activeColor;
    }

    public void setColorAsDouble(double color) {
        led.setPosition(color);
    }

    public double getColorAsDouble() {
        return led.getPosition();
    }
}