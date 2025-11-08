package practice_coding_test;

public class Phone extends SmartDevice implements Connectable, Portable {
    private String networkName;

    public Phone(String brand, int batteryLevel) {
        super(brand, batteryLevel);
    }

    @Override
    void powerOn() {
        System.out.println("Phone is starting up...");
    }

    @Override
    public void connectWiFi(String networkName) {
        System.out.println("Connecting to WiFi network: " + networkName);
        this.networkName = networkName;
    }

    @Override
    public void carryAround() {
        System.out.println("Carrying phone around easily.");
    }

    public void makeCall(String number) {
        System.out.println("Calling " + number + " right now!");
    }

    public String getNetworkName() {
        return this.networkName;
    }
}
