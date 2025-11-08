package practice_coding_test;

public interface Connectable {
    void connectWiFi(String networkName);

    default void disconnect() { // if I didn't use default by default it shouldn't be default right?
        System.out.println("Disconnected from network");
    }
}
