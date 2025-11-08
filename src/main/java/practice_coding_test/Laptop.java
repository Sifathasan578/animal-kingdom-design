package practice_coding_test;

public class Laptop extends SmartDevice implements Connectable{
    private String networkName;

    public Laptop(String brand, int batteryLevel) {
        super(brand, batteryLevel);
    }

    @Override
    void powerOn() {
        System.out.println("Laptop booting...");
    }

    @Override
    public void connectWiFi(String networkName) {
        System.out.println("Connecting to WiFi network: " + networkName);
        this.networkName = networkName;
    }

    public void code() {
        System.out.println("Coding in java");
    }

    public String getNetworkName() {
        return networkName;
    }
}
