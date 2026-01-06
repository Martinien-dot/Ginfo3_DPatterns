package smarthome;

public class MainApp {
    public static void main(String[] args) {
        HomeHub hub = HomeHub.getInstance();
        RemoteControl remote = new RemoteControl();

        System.out.println("--- 🏗️ Construction de la Maison (Composite) ---");
        
        // 1. Création des appareils individuels
        SmartDevice l1 = DeviceFactory.createDevice("light", "Plafonnier");
        SmartDevice l2 = DeviceFactory.createDevice("light", "Lampe de table");
        SmartDevice t1 = DeviceFactory.createDevice("thermostat", "Radiateur");
        
        SmartDevice lCuisine = DeviceFactory.createDevice("light", "Spot Cuisine");

        // 2. Création des pièces (Composite)
        SmartRoom salon = new SmartRoom("Grand Salon");
        SmartRoom cuisine = new SmartRoom("Cuisine");

        // 3. On remplit le salon
        salon.addDevice(l1);
        salon.addDevice(l2);
        salon.addDevice(t1);

        // 4. On remplit la cuisine
        cuisine.addDevice(lCuisine);

        // 5. On ajoute tout au Hub
        hub.addDevice(salon);
        hub.addDevice(cuisine);

        // --- TEST DU COMPOSITE ---
        System.out.println("\n--- 🎮 Test : Contrôle de Groupe ---");
        
        // On configure la télécommande pour piloter TOUT le salon d'un coup
        Command salonOn = new TurnOnCommand(salon);
        remote.setCommand(salonOn);
        
        remote.pressButton(); // Doit allumer les 2 lampes et le radiateur !
        
        System.out.println("\n--- ↩️ Oups, on sort du salon (Undo) ---");
        remote.pressUndo(); // Doit tout éteindre

        // État final
        hub.showStatus();
    }
}