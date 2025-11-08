package practice_coding_test;

public class Smartwatch extends SmartDevice implements Portable {
    public Smartwatch(String brand, int batteryLevel) {
        super(brand, batteryLevel);
    }

    @Override
    void powerOn() {
        System.out.println("Smartwatch activated.");
    }

    @Override
    public void carryAround() {
        System.out.println("Carrying smart watch around easily.");
    }

    public void trackSteps(int steps) {
        System.out.println("Tracking " + steps + " steps!");
    }
}