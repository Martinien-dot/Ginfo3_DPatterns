package smarthome;

// --- LUMIÈRE ---
class Light implements SmartDevice {
    private String id;
    private boolean on = false;

    public Light(String id) { this.id = id; }

    @Override
    public void turnOn() {
        on = true;
        System.out.println("💡 [Lumière " + id + "] : ALLUMÉE");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("🌑 [Lumière " + id + "] : ÉTEINTE");
    }

    @Override
    public String getId() { return id; }

    @Override
    public String getStatus() { return on ? "ON" : "OFF"; }
}

// --- THERMOSTAT ---
class Thermostat implements SmartDevice {
    private String id;
    private boolean active = false;
    private int temperature = 19;

    public Thermostat(String id) { this.id = id; }

    @Override
    public void turnOn() {
        active = true;
        temperature = 21;
        System.out.println("🔥 [Thermostat " + id + "] : CHAUFFAGE ACTIF (Target: " + temperature + "°C)");
    }

    @Override
    public void turnOff() {
        active = false;
        temperature = 19;
        System.out.println("❄️ [Thermostat " + id + "] : EN VEILLE (Eco: " + temperature + "°C)");
    }

    @Override
    public String getId() { return id; }
    @Override
    public String getStatus() { return active ? "Chauffe (" + temperature + "°C)" : "Veille"; }
}

// --- VOLET (BLIND) ---
class Blind implements SmartDevice {
    private String id;
    private boolean open = false;

    public Blind(String id) { this.id = id; }

    @Override
    public void turnOn() {
        open = true;
        System.out.println("⬆️ [Volet " + id + "] : OUVERT (Monté)");
    }

    @Override
    public void turnOff() {
        open = false;
        System.out.println("⬇️ [Volet " + id + "] : FERMÉ (Descendu)");
    }

    @Override
    public String getId() { return id; }
    @Override
    public String getStatus() { return open ? "Ouvert" : "Fermé"; }
}