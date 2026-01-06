package smarthome;

public interface SmartDevice {
    void turnOn();
    void turnOff();
    String getId();
    String getStatus();
}