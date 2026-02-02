package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SelectCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Kicker extends SubsystemBase {
    private Servo kicker;
    private Telemetry telemetry;

    private boolean kickerExtended = false;
    public Kicker(HardwareMap hMap, Telemetry telemetry){
        this.kicker = hMap.get(Servo.class, "kicker");
    }

    private void setKickerExtended(boolean extended) {
        this.kickerExtended = extended;
    }

    /**
     * Moves the kicker to the inputted position
     * @param millis Milliseconds to wait before timeout
     * @param pos The position to move to
     * @return RunCommand
     */
    private Command setPos(int millis, double pos) {
        return new RunCommand(() -> kicker.setPosition(pos), this).withTimeout(millis);
    }

    public Command pushBall(int millis) {
        return setPos(millis, 0.123f ).whenFinished(() -> setKickerExtended(true));
    }
    public Command pushBall() {
        return pushBall(150);
    }

    /**
     * Retracts the
     * @param millis Milliseconds to wait before timeout
     * @return RunCommand
     */
    public Command retract(int millis) {
        return setPos(millis, 0.01).whenFinished(() -> setKickerExtended(false));
    }

    /**
     * Retracts the kicker
     * @return RunCommand
     */
    public Command retract(){
        return retract(200);
    }

    public Command safeExtend() {
        return new SelectCommand(() -> kickerExtended ? new InstantCommand() : pushBall());
    }


}
