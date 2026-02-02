package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.util.Util;

// TODO
// axon mini plus (https://docs.axon-robotics.com/archive/mini)
public class Hood extends SubsystemBase {
    private Servo leftServo;
    private Servo rightServo;
    private Aimer aimer;
    private final float MIN_ANGLE = 30f;
    private final float MAX_HOOD_ANGLE = MIN_ANGLE + 25;
    private final double TICKS_HOOD_ANGLE_RATIO = 91800d / 3617379;

    // Servo starts at 0 and goes to 25 degrees, hood angle has a 30 degree starting angle
    private double hoodAngle = MIN_ANGLE;
    private double servoAngle;

    public Hood(HardwareMap hardwareMap, Aimer aimer) {
        this.leftServo = hardwareMap.get(Servo.class, "leftHoodServo");
//        this.rightServo = hardwareMap.get(Servo.class, "rightHoodServo");
        this.leftServo.setPosition(MIN_ANGLE);
//        this.rightServo.setPosition(0);
        this.aimer = aimer;
    }

    private double getTicksForAngle(double angle) {
        return TICKS_HOOD_ANGLE_RATIO * angle;
    }

    public void setPosition(double hoodAngle) {
        this.hoodAngle = Util.clamp(hoodAngle, MIN_ANGLE, MAX_HOOD_ANGLE);
        servoAngle = this.hoodAngle - MIN_ANGLE;
        leftServo.setDirection(Servo.Direction.REVERSE);
        leftServo.setPosition(getTicksForAngle(servoAngle));
    }

    public double getHoodAngle() {
        return hoodAngle;
    }

    public double getServoAngle(){
        return servoAngle;
    }

    public Command setPositionCmd(double angle) {
        return new InstantCommand(()->setPosition(angle), this);
    }

    public Command zeroCmd() {
        return new InstantCommand(() -> setPosition(MIN_ANGLE), this);
    }

    public Command extendToMaxCmd() {
        return  new InstantCommand(()->{setPosition(MAX_HOOD_ANGLE);}, this);
    }


}

