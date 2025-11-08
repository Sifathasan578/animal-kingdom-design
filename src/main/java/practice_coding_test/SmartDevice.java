package practice_coding_test;

public abstract class SmartDevice {
    private String brand;
    private int batteryLevel;

    public SmartDevice(String brand, int batteryLevel) {
        this.brand = brand;
        this.batteryLevel = batteryLevel;
    }

    abstract void powerOn(); // will be implemented later on child classes!

    void charge(int percent) {
        batteryLevel = Math.min(100, batteryLevel + percent);
    }

    void charge(int percent, boolean fastCharge) {
        if(fastCharge) {
            batteryLevel = Math.min(100, batteryLevel + percent + 10); // how to show it increases faster? by adding +1 each time!
        }
        else {
            batteryLevel += percent;
        }
    }

    public String getBrand() {
        return brand;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }
}
