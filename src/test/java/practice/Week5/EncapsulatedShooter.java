package practice.Week5;

/**
 * Practice Problem 1.1 & 1.2: Access Modifiers & Encapsulation
 */
public class EncapsulatedShooter {
    private double currentVoltage = 0.0;
    private final double MAX_VOLTAGE = 12.0;

    /**
     * Sets the target voltage for the shooter, clamping to [-12.0, 12.0] V.
     */
    public void setVoltage(double requestedVoltage) {
        if (requestedVoltage > MAX_VOLTAGE) {
            currentVoltage = 12.0;
        } else if (requestedVoltage < -1*MAX_VOLTAGE) {
            currentVoltage = -12.0;
        } else {
            currentVoltage = requestedVoltage;
        }
        // Finish method
    }
    public double getVoltage() {
        return currentVoltage;
    }
    
    // create method "getVoltage" that returns currentVoltage
}