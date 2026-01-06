package smarthome;

import java.util.ArrayList;
import java.util.List;

public class HomeHub {
    // Variable statique pour stocker l'instance unique
    private static HomeHub instance;
    
    // Liste de tous les appareils enregistrés
    private List<SmartDevice> myDevices = new ArrayList<>();

    // Constructeur PRIVÉ : Personne ne peut faire "new HomeHub()"
    private HomeHub() {
        System.out.println(">> 🖥️ Serveur SmartHome démarré...");
    }

    // Point d'accès global
    public static synchronized HomeHub getInstance() {
        if (instance == null) {
            instance = new HomeHub();
        }
        return instance;
    }

    // Gestion des appareils
    public void addDevice(SmartDevice device) {
        myDevices.add(device);
        System.out.println(">> [+] Nouvel appareil connecté au Hub : " + device.getId());
    }
    
    // Contrôle global (Exemple de méthode puissante du Hub)
    public void switchAllOff() {
        System.out.println("\n>> 🌙 Mode Nuit : Extinction générale...");
        for (SmartDevice d : myDevices) {
            d.turnOff();
        }
    }

    public void showStatus() {
        System.out.println("\n--- 📊 Rapport d'État de la Maison ---");
        for (SmartDevice d : myDevices) {
            System.out.printf("- %-15s : %s%n", d.getId(), d.getStatus());
        }
        System.out.println("--------------------------------------");
    }
}