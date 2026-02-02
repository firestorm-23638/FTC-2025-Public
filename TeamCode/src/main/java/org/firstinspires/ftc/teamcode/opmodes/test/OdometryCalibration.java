package org.firstinspires.ftc.teamcode.opmodes.test;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.ArcadeDrive;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

@TeleOp(name = "Odometry Calibration", group = "Test")
public class OdometryCalibration extends CommandOpMode {
    private Drivetrain drivetrain;
    private GamepadEx gamepadEx;

    private Pose recordedPose180 = null;
    private boolean hasRecorded180 = false;

    @Override
    public void initialize() {
        gamepadEx = new GamepadEx(gamepad1);
        drivetrain = new Drivetrain(hardwareMap, new Pose(0, 0, 0));
        register(drivetrain);

        telemetry.setMsTransmissionInterval(50);
        telemetry.addLine("=== ODOMETRY POD CALIBRATION ===");
        telemetry.addLine("\nInstructions:");
        telemetry.addLine("1. Press [A] to reset pose to (0, 0, 0°)");
        telemetry.addLine("2. Manually rotate robot exactly 180° CCW");
        telemetry.addLine("3. Press [B] to record position at 180°");
        telemetry.addLine("4. Apply corrections to Constants.java");
        telemetry.update();

        // Button bindings
        gamepadEx.getGamepadButton(GamepadKeys.Button.A).whenPressed(() -> {
            drivetrain.setPose(new Pose(0, 0, 0));
            recordedPose180 = null;
            hasRecorded180 = false;
        });

        gamepadEx.getGamepadButton(GamepadKeys.Button.B).whenPressed(() -> {
            if (!hasRecorded180) {
                recordedPose180 = new Pose(
                    drivetrain.getPosition().getX(),
                    drivetrain.getPosition().getY(),
                    drivetrain.getPosition().getHeadingRadians()
                );
                hasRecorded180 = true;
            }
        });


        drivetrain.setDefaultCommand(new ArcadeDrive(drivetrain,
            () -> 0,
            () -> 0,
            () -> gamepadEx.getRightX()
        ));

        // Continuous telemetry updates
        schedule(new RunCommand(() -> {
            double heading = drivetrain.getPosition().getHeadingDegrees();
            double x = drivetrain.getPosition().getX();
            double y = drivetrain.getPosition().getY();

            // Current values from Constants.java
            double currentStrafePodX = Constants.localizerConstants.strafePodX;
            double currentForwardPodY = Constants.localizerConstants.forwardPodY;

            telemetry.addData("Status", "Press [A] to reset | [B] to record at 180°");
            telemetry.addLine();
            telemetry.addData("X Position", "%.2f inches", x);
            telemetry.addData("Y Position", "%.2f inches", y);
            telemetry.addData("Heading", "%.1f degrees", heading);
            telemetry.addLine();

            if (hasRecorded180 && recordedPose180 != null) {
                double heading180 = Math.toDegrees(recordedPose180.getHeading());
                double x180 = recordedPose180.getX();
                double y180 = recordedPose180.getY();

                // At 180° rotation, the position offset represents the diameter of the drift circle
                // divided by 2 (since we're halfway around the circle)
                //
                // The relationship:
                // - If forwardPodY is wrong by ΔY, rotating 180° causes X drift = 2 * ΔY
                // - If strafePodX is wrong by ΔX, rotating 180° causes Y drift = -2 * ΔX
                //
                // Therefore:
                // forwardPodY_correction = x180 / 2
                // strafePodX_correction = -y180 / 2

                double forwardPodYCorrection = x180 / 2.0;
                double strafePodXCorrection = -y180 / 2.0;

                telemetry.addLine("=== RECORDED AT 180° ===");
                telemetry.addData("Heading at record", "%.1f degrees", heading180);
                telemetry.addData("X at 180°", "%.2f inches", x180);
                telemetry.addData("Y at 180°", "%.2f inches", y180);
                telemetry.addLine();
                telemetry.addLine("=== RECOMMENDED CORRECTIONS ===");
                telemetry.addData("Current strafePodX", "%.2f", currentStrafePodX);
                telemetry.addData("New strafePodX", "%.2f", currentStrafePodX + strafePodXCorrection);
                telemetry.addData("Current forwardPodY", "%.2f", currentForwardPodY);
                telemetry.addData("New forwardPodY", "%.2f", currentForwardPodY + forwardPodYCorrection);
                telemetry.addLine();

                // Calculate circle radius (distance from origin at 180°)
                double radius = Math.sqrt(x180 * x180 + y180 * y180);
                telemetry.addData("Drift circle radius", "%.2f inches", radius);

                if (radius < 0.25) {
                    telemetry.addLine("✓ Calibration looks good!");
                } else {
                    telemetry.addLine("⚠ Apply corrections and re-test");
                }
            } else {
                telemetry.addLine("⚠ Rotate to 180° and press [B] to record");
            }

            telemetry.update();
        }));
    }
}
