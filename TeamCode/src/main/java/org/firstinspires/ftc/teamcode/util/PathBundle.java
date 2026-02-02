package org.firstinspires.ftc.teamcode.util;

import com.arcrobotics.ftclib.command.Command;
import com.pedropathing.paths.PathChain;

import org.firstinspires.ftc.teamcode.commands.FollowPathCommand;
import org.firstinspires.ftc.teamcode.commands.SlowFollowPath;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

import java.util.HashMap;

public abstract class PathBundle {
    protected Drivetrain drivetrain;
    protected HashMap<String, PathChain> paths;


    public abstract void createPaths(Drivetrain drivetrain);

    public Command followPath(String pathname) {
        return new FollowPathCommand(drivetrain, paths.get(pathname));
    }

    public Command followPath(String pathname, double speed) {
        return new SlowFollowPath(drivetrain, paths.get(pathname), speed);
    }

}
