package smarthome;

import java.util.ArrayList;
import java.util.List;

public class SmartRoom implements SmartDevice {
    private String name;
    private List<SmartDevice> children = new ArrayList<>();

    public SmartRoom(String name) {
        this.name = name;
    }

    public void addDevice(SmartDevice device) {
        children.add(device);
    }

    public void removeDevice(SmartDevice device) {
        children.remove(device);
    }

    @Override
    public void turnOn() {
        System.out.println("\n--- ⚡ Activation de la pièce : " + name + " ---");
        for (SmartDevice device : children) {
            device.turnOn(); // Récursion magique
        }
    }

    @Override
    public void turnOff() {
        System.out.println("\n--- 💤 Extinction de la pièce : " + name + " ---");
        for (SmartDevice device : children) {
            device.turnOff();
        }
    }

    @Override
    public String getId() {
        return name + " (Groupe)";
    }

    @Override
    public String getStatus() {
        return children.size() + " appareils";
    }
}