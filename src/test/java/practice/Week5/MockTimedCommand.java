package practice.Week5;

import edu.wpi.first.wpilibj2.command.Command;

/**
 * Practice Problem 3.1: Command Execution Tracker
 */
public class MockTimedCommand extends Command {
    /*
     * Create each variable
     * wasInitialized (false)
     * executeCount (0)
     * wasEnded (false)
     * endInterruptedValue (false)
     */
    boolean wasInitialized = false;
    int executeCount = 0;
    boolean wasEnded = false;
    boolean endInterruptedValue = false;
    @Override
    public void initialize() {
        wasInitialized = true;
        // set wasInitialized to true
    }

    @Override
    public void execute() {
        // add 1 to executeCount
        executeCount = executeCount + 1;
    }
    // TODO Uncomment method
    // return if executeCount is greater or equal to 5
    @Override
    public boolean isFinished() {
        if (executeCount >= 5) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void end(boolean interrupted) {
        wasEnded = true;
        // set endInterruptedValue to interrupted paramater
        endInterruptedValue = interrupted;
    }
}