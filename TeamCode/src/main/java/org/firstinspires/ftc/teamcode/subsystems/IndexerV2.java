package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.command.WaitUntilCommand;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.Config;
import org.firstinspires.ftc.teamcode.util.MathUtil;
import org.firstinspires.ftc.teamcode.util.Util;

import java.util.function.BooleanSupplier;

public class IndexerV2 extends SubsystemBase {
    public final static float encoderResolution = 4096f;
    public final static float encoderResolution180 = encoderResolution/2;
    public final static float encoderResolution120 = encoderResolution / 3;
    public final static float encoderResolution60 = encoderResolution120 / 2;
    public final static float encoderResolution240 = encoderResolution120 * 2;
    public final static double kP = 0.0006528649371918062;
    public final static double kD = 0.0000610160/2f;
    private final int LIFT_POSITION = -575; // the position where the kicker starts to lift the ball

    public enum IndexerState {
        INTAKE_FRONT,
        INTAKE_BACK
    }

    protected IndexerState currentState;
    protected IndexerState desiredState;
    protected DcMotorEx indexerMotor;

    private Intake intake;
    private Telemetry telemetry;
    private double indexerPosition;
    private static double targetPosition = 0;
    private double currentPosition;
    private int currentSlot = 0;
    private int encoderDirection = -1;
    private double maxPower = 1;
    private final IntakeIndex[] slots = {new IntakeIndex(), new IntakeIndex(), new IntakeIndex()};
    private double cachedVelocity = 0;

    public int getBallCount() {
        return ballCount;
    }

    int ballCount = 0;
    int totalBallsCollected = 0;
    private long lastBallEnteredTime = System.nanoTime();

    public IndexerV2(HardwareMap hw, Intake intake, Telemetry telemetry){
        indexerMotor = hw.get(DcMotorEx.class, "indexerMotor");
        this.intake = intake;
        this.telemetry = telemetry;
    }

    @Override
    public void periodic() {
        currentPosition = encoderDirection * indexerMotor.getCurrentPosition();
        double err =  currentPosition - targetPosition;

        // Cache velocity read to avoid multiple hardware calls
        cachedVelocity = encoderDirection * indexerMotor.getVelocity();
        double velError = cachedVelocity - 0;

        double power = Util.clamp(-(kP * err) - (kD * velError), -maxPower, maxPower);

        // beam break broken and not broken last iteration
//        if (intake.isIntaking() && intake.getAllowBallCheck() && debouncedTime(500)) {
//            lastBallEnteredTime = System.currentTimeMillis();
//            ballCount = Math.min(3, ballCount + 1);
//            totalBallsCollected += 1;
////            newBallTrigger = true;
//        }

        indexerMotor.setPower(power + Math.signum(power)*0.01);
    }

    private boolean debouncedTime(double timeThresholdMS) {
        double dt = System.currentTimeMillis() - lastBallEnteredTime;
        return (dt > timeThresholdMS);
    }

    public void rotate120(boolean ccw){
        intake.setBallCheckOn(false);
        if(ccw) {
            targetPosition += encoderResolution120;
            currentSlot = MathUtil.modPlusOne(currentSlot);
        }

        else{
            targetPosition -= encoderResolution120;
            currentSlot = MathUtil.modMinusOne(currentSlot);
        }

    }

    public void prepareToShoot(boolean careAboutOrder) {
        targetPosition += (encoderResolution240);
    }

    public void prepareToIntake(boolean careAboutOrder){
        targetPosition -= (encoderResolution240);
    }

    public void rotateToShoot(){
        intake.setBallCheckOn(false);
        targetPosition += encoderResolution + encoderResolution;
    }

    public void shiftToIntakeFront() {
        if (currentState == IndexerState.INTAKE_BACK && desiredState == IndexerState.INTAKE_FRONT) {
            targetPosition += encoderResolution180;
            currentState = desiredState;
        }

    }

    public void shiftToIntakeBack() {
        if(currentState == IndexerState.INTAKE_FRONT && desiredState == IndexerState.INTAKE_BACK) {
            targetPosition += encoderResolution180;
            currentState = desiredState;
        }
    }

    public double getPosition() {
        return indexerPosition;
    }

    public void setSlotColors(String pattern) {

        for(int i = 0; i<3; i++){
            //"PGP"
            if (pattern.charAt(i) == 'P') {
                slots[i].state = Indexer.SlotState.PURPLE;
            }

            if (pattern.charAt(i) == 'G') {
                slots[i].state = Indexer.SlotState.GREEN;
            }

            if (pattern.charAt(i) == 'E') {
                slots[i].state = Indexer.SlotState.EMPTY;
            }

        }

    }

    public void setCurrentSlotColor(char color) {
        if(color == 'G'){
            slots[currentSlot].state = Indexer.SlotState.GREEN;
        }

        else{
            slots[currentSlot].state = Indexer.SlotState.PURPLE;
        }

    }


    public char getStateLetter(Indexer.SlotState slotState){
        if(slotState.equals(Indexer.SlotState.GREEN)){
            return 'G';
        }
        if(slotState.equals(Indexer.SlotState.PURPLE)){
            return 'P';
        }
        return 'E';

    }

    public int getBestStartingLocation(){
        char[] balls = {getStateLetter(slots[0].getState()),
                getStateLetter(slots[1].getState()),
                getStateLetter(slots[2].getState()),
                getStateLetter(slots[0].getState()),
                getStateLetter(slots[1].getState()),
                getStateLetter(slots[2].getState()),
        };

        char[] motif = Config.getMotif();
        for(int i = 0; i < balls.length; i++){
            if(i == 4)
                return 0;

            if(balls[i] == motif[0] && balls[i+1] == motif[1] && balls[i+2] == motif[2])
                return i;
        }
        return 0;
    }

    public void moveToSlot(int slot) {
        if (slot > 2 || slot < 0)
            throw new IllegalArgumentException("Slot must be between 0 and 2");

        int indexDelta = slot - currentSlot;
        if (slot == 0 && currentSlot == 2) {
            indexDelta = 1;
        } else if (slot == 2 && currentSlot == 0) {
            indexDelta = -1;
        }

        boolean dir = indexDelta > 0;
        for (int i = 0; i < Math.abs(indexDelta); i++) {
            rotate120(dir);
        }

        currentSlot = slot;

    }

    public int getIntakeIndex() {
        return currentSlot;
    }

    public boolean isCurrentSlotEmpty() {
        return slots[currentSlot].isEmpty();
    }

    public double getTargetPosition() {
        return targetPosition;
    }

    public double getCurrentPosition() {
        return currentPosition;
    }
    public boolean isFull() {
        for (IntakeIndex slot : slots) {
            if (slot.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void setMaxPower(double newMaxPower) {
        maxPower = newMaxPower;
    }

    public Command setMaxPowerCmd(double newMaxPower) {
        return new InstantCommand(()->{
            setMaxPower(newMaxPower);
        });
    }

    public void setToMaxPower() {
        this.indexerMotor.setPower(1);
    }

    public Command setToMaxPowerCmd() {
        return new InstantCommand(this::setToMaxPower);
    }
    public Command setCurrentSlotColorCmd(){
        return new InstantCommand(()->{
            setCurrentSlotColor('P');
            ballCount += 1;
        });
    }

    public Command prepareToShootCmd(boolean careAboutOrder){
        return new InstantCommand(()->this.prepareToShoot(careAboutOrder));
    }

    public Command prepareToIntakeCmd(boolean careAboutOrder){
        return new InstantCommand(()->this.prepareToIntake(careAboutOrder));
    }
    public Command waitUntilThen(BooleanSupplier condition, Runnable action) {
        return new CommandBase() {
            private boolean done = false;

            @Override
            public void initialize() {
                done = false;
            }

            @Override
            public void execute() {
                if (!done && condition.getAsBoolean()) {
                    done = true;
                }
            }

            @Override
            public boolean isFinished() {
                return done;
            }

            @Override
            public void end(boolean interrupted) {
                if (!interrupted) action.run();
            }
        };
    }

    public void resetBallCount() {
        this.ballCount = 0;
        setSlotColors("EEE");
    }


    public Command resetBallCountCmd() {
        return new InstantCommand(this::resetBallCount);
    }

    // Returns true when the spindexer is close to the next slot it needs to rotate to
    public Command nearTarget() {
        return waitUntilThen(
                () -> currentPosition > targetPosition - 50 && currentPosition < targetPosition + 50,
                () -> intake.setBallCheckOn(true)
        );
    }

    public CommandBase goToBestStartingLocationCmd() {
        return new InstantCommand(() -> {
            int index = getBestStartingLocation();
            moveToSlot(index);
        });
    }

    public Command rotate120Cmd(boolean ccw){
        return new SequentialCommandGroup(
            new InstantCommand(()->{rotate120(ccw);}),
            nearTarget()
        );
    }

    public Command rotateShootCmd(){
        return new InstantCommand(this::rotateToShoot);
    }

    public Command shiftToIntakeFrontCmd(){
        return new InstantCommand(this::shiftToIntakeFront);
    }

    public Command shiftToIntakeBackCmd(){
        return new InstantCommand(this::shiftToIntakeBack);
    }

    public Command setSlotColorsCmd(String motif){
        return new InstantCommand(()-> setSlotColors(motif));
    }

    public CommandBase goToSlotCmd(int slot) {
        return new InstantCommand(() -> moveToSlot(slot));
    }

    public enum SlotState {EMPTY, GREEN, PURPLE}

    public static class IntakeIndex {
        private Indexer.SlotState state;

        public IntakeIndex() {
            this.state = Indexer.SlotState.EMPTY;
        }

        public Indexer.SlotState getState() {
            return state;
        }

        public boolean isEmpty() {
            return (state == Indexer.SlotState.EMPTY);
        }
    }
}
