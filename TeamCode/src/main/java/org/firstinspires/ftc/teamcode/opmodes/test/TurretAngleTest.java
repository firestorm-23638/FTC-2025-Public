package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

@TeleOp(name = "Turret Angle Test", group = "Tests")
public class TurretAngleTest extends CommandOpMode {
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

//        turret.setAngle(0);

        schedule(new RunCommand(telemetry::update));
        schedule(new RunCommand(()->{
            telemetry.addData("turretHeadingDeg", turret.currentRotDeg);
            turret.faceGoal();
        }
        ));
    }
}
