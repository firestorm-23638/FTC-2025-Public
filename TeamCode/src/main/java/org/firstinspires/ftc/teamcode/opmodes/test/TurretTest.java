package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.util.LimitSwitch;

@TeleOp(name = "Turret Test", group = "Tests")
public class TurretTest extends CommandOpMode {
    private Drivetrain drivetrain;
    private Turret turret;
//    private LimitSwitch limitSwitch;
    private GamepadEx operator;
    private GamepadEx operator2;
    private Aimer aimer;
//    private Drivetrain drivetrain;
    private double angle = 0;
    private final boolean IS_BLUE = true;
    private final Pose BLUE_STARTING_POS = new Pose(25.733, 123.2, Math.toRadians(315));

    private final Pose RED_STARTING_POS = new Pose(115.109402086, 135.240909836, Math.toRadians(225));

    public Pose startPose(){
        return (IS_BLUE ? BLUE_STARTING_POS : RED_STARTING_POS);
    }

    @Override
    public void initialize() {
        this.operator = new GamepadEx(this.gamepad1);
        this.operator2 = new GamepadEx(this.gamepad2);
//        this.limitSwitch = new LimitSwitch(hardwareMap.get(DigitalChannel.class, "zeroSwitch"), telemetry);
        this.drivetrain = Drivetrain.getInstance(hardwareMap, startPose(), true);
        this.aimer = new Aimer(drivetrain, IS_BLUE); // assuming blue goal for now
        this.turret = new Turret(hardwareMap, drivetrain, aimer, telemetry);

        turret.setAngle(0);

        operator.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed
                (() -> changeAngle(true));
        operator.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(() -> changeAngle(false));
        operator.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(turret::rezero);
        // face goal
        operator.getGamepadButton(GamepadKeys.Button.A).whenPressed(turret::faceGoal);

        operator2.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(() -> changeAngle(true));
        operator2.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(() -> changeAngle(false));
        operator2.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(turret::rezero);
        // face goal
        operator2.getGamepadButton(GamepadKeys.Button.A).whenPressed(turret::faceGoal);

        schedule(new RunCommand(telemetry::update));
        schedule(new RunCommand(()->{
            telemetry.addData("x", drivetrain.getPosition().getX());
            telemetry.addData("y", drivetrain.getPosition().getY());
            telemetry.addData("robotHeadingRad", drivetrain.getPosition().getHeadingRadians());
            telemetry.addData("robotHeadingDeg", drivetrain.getPosition().getHeadingDegrees());
            telemetry.addData("turretHeadingDeg", turret.currentRotDeg);
            turret.faceGoal();
        }
        ));
    }

    public void changeAngle(boolean increaseAngle) {
        angle += (increaseAngle) ? 15 : -15;

        // had the same logic error as the convertToNormal() in the turret class; fixed
        angle %= 360;

        // hard clamp
        if (angle <= 0) {
            angle = (360 + angle);
        }

        turret.setAngle(angle);
    }

}
