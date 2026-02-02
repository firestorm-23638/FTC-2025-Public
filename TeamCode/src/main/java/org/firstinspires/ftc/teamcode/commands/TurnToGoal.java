package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Aimer;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.LaunchParams;


import java.util.function.DoubleSupplier;

public class TurnToGoal extends CommandBase {
    private Drivetrain drivetrain;
    private DoubleSupplier x,y;
    private Aimer aimer;

    public TurnToGoal(Drivetrain drivetrain,
                       Aimer aimer,
                       DoubleSupplier x,
                       DoubleSupplier y
                       ) {

        this.drivetrain = drivetrain;
        this.x = x;
        this.y = y;
        this.aimer = aimer;

        addRequirements(this.drivetrain);
    }
    @Override
    public void initialize() {
        drivetrain.startTeleOpDrive();
    }

    @Override
    public void execute() {
        LaunchParams launchParams = aimer.aimTurret();
        double yaw = launchParams.yawRadians;


        double rotPow = (Math.toDegrees(yaw)/60d);

        if(Math.abs(rotPow)>0.5){
            rotPow= Math.signum(rotPow)*0.5;
        }

        drivetrain.updateTeleOpDrive(-x.getAsDouble(), y.getAsDouble(), rotPow, true);
    }

    @Override
    public boolean isFinished() {
        return super.isFinished();
    }

    @Override
    public void end(boolean interrupted) {
        super.end(interrupted);
    }

}
