package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.command.WaitUntilCommand;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.Debouncer;
import org.firstinspires.ftc.teamcode.util.Hysteresis;
import org.firstinspires.ftc.teamcode.util.detectors.JamChecker;

public class Intake extends SubsystemBase {
    private CRServo intakeBackLeft;
    private CRServo intakeBackRight;
    private CRServo intakeFrontLeft;
    private CRServo intakeFrontRight;

    private DcMotorEx intakeRoller;
    private DigitalChannel beamBreak;
    private Telemetry telemetry;
    private boolean isIntaking = false;
    private JamChecker jamChecker;
    private int ballCount = 0;
    private int totalBallsCollected = 0;
    private boolean newBallTrigger = false;

    public boolean getAllowBallCheck() {
        return allowBallCheck;
    }

    private boolean allowBallCheck = true;

    public Intake(HardwareMap hMap, Telemetry telemetry) {
//        intakeRoller = hMap.get(DcMotorEx.class, "intakeRoller");
//        intakeRoller.setDirection(DcMotorSimple.Direction.REVERSE);
        beamBreak = hMap.digitalChannel.get("beamBreak");
        this.telemetry = telemetry;
        //jamChecker = new JamChecker(intakeRoller, 3);

        intakeBackLeft = hMap.get(CRServo.class, "intakeBackLeft");
        intakeBackRight = hMap.get(CRServo.class, "intakeBackRight");
        intakeFrontLeft = hMap.get(CRServo.class, "intakeFrontLeft");
        intakeFrontRight = hMap.get(CRServo.class, "intakeFrontRight");
    }

    @Override
    public void periodic() {
        super.periodic();
    }

    public CommandBase stop() {

        return new InstantCommand(() ->
        {
            intakeFrontLeft.setPower(0);
            intakeBackLeft.setPower(0);
            intakeFrontRight.setPower(0);
            intakeBackRight.setPower(0);

            isIntaking = false;
        }
                , this);
    }

    public CommandBase intakeBall() {
        return new InstantCommand(() -> {
            intakeFrontLeft.setPower(1);
            intakeBackLeft.setPower(1);
            intakeFrontRight.setPower(-1);
            intakeBackRight.setPower(-1);

            isIntaking = true;
        }, this);
    }

    public CommandBase ejectBall() {
        return new InstantCommand(() -> {
            intakeFrontLeft.setPower(-1);
            intakeBackLeft.setPower(-1);
            intakeFrontRight.setPower(1);
            intakeBackRight.setPower(1);

            isIntaking = true;
        }, this);
    }

    public boolean checkJam(){
        return false;
    }
    public boolean isBeamBroken() {
        return beamBreak.getState();
    }

    /**
     * Allows the beam break to check for new balls
     * @param enabled
     */
    public void setBallCheckOn(boolean enabled) {
        allowBallCheck = enabled;
    }

    public Command setBallCheckOnCmd(boolean enabled) {
        return new InstantCommand(()->{
            setBallCheckOn(enabled);
        });
    }
    public void decrementBallCount() { ballCount = Math.max(0, ballCount - 1); }

    public CommandBase waitUntilArtifactInjested() {
        return new WaitUntilCommand(this::isBeamBroken);
    }

    public boolean isIntaking() {
        return isIntaking;
    }
}
