package practice_coding_test;

public class Main {
    public static void main(String[] args) {
        SmartDevice phone = new Phone("Samsung", 60);
        SmartDevice laptop = new Laptop("Dell", 75);
        SmartDevice watch = new Smartwatch("Apple", 40);

        // Run time polymorphism
        SmartDevice[] devices = {phone, laptop, watch};
        for(SmartDevice device: devices) {
            device.powerOn(); // dynamic polymorphism
        }

        System.out.println("Phone's battery level is at " + phone.getBatteryLevel());
        System.out.println("Laptop's battery level is at " + laptop.getBatteryLevel());
        System.out.println("Smart watch's battery level is at " + watch.getBatteryLevel());

        // Method Overloading
        phone.charge(5);
        System.out.println("Phone's battery level at charging is " + phone.getBatteryLevel());

        phone.charge(5, true);
        System.out.println("Phone's battery level at fast charging is " + phone.getBatteryLevel());

        // Interface usage
        Portable.info();
        Phone phone1 = new Phone("Oppo", 45);
        phone1.carryAround();
        phone1.connectWiFi("HomeNetwork");
        System.out.println("Connected to the network: " + phone1.getNetworkName());
        phone1.disconnect();

        Laptop laptop1 = new Laptop("Asus", 95);
        laptop1.connectWiFi("Sifat332");
        System.out.println("Connected to the network: " + laptop1.getNetworkName());
        laptop1.disconnect();

        Smartwatch smartwatch = new Smartwatch("Haylou", 99);
        smartwatch.carryAround();
        smartwatch.trackSteps(500);


        SmartDevice device = new Phone("Apple", 60); // Upcasting
        ((Phone) device).makeCall("01819XXXXXX");
    }
}
