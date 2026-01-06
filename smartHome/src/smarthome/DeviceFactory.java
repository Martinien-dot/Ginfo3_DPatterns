package smarthome;

public class DeviceFactory {
    // Méthode statique de fabrication
    public static SmartDevice createDevice(String type, String name) {
        if (type.equalsIgnoreCase("light")) {
            return new Light(name);
        } else if (type.equalsIgnoreCase("thermostat")) {
            return new Thermostat(name);
        } else if (type.equalsIgnoreCase("blind")) {
            return new Blind(name);
        } else {
            throw new IllegalArgumentException("Type d'appareil inconnu : " + type);
        }
    }
}