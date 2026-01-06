package smarthome;

import java.util.ArrayList;
import java.util.List;

// Classe de base pour tous les capteurs (Gère la liste des observateurs)
abstract class Sensor {
    private List<Observer> observers = new ArrayList<>();
    protected String location;

    public Sensor(String location) {
        this.location = location;
    }

    public void addObserver(Observer obs) {
        observers.add(obs);
    }

    public void removeObserver(Observer obs) {
        observers.remove(obs);
    }

    // Notifie tout le monde quand quelque chose change
    protected void notifyObservers(boolean detected) {
        for (Observer obs : observers) {
            obs.update(location, detected);
        }
    }
}

// Capteur de Mouvement Concret
class MotionSensor extends Sensor {

    public MotionSensor(String location) {
        super(location);
    }

    public void detectMovement() {
        System.out.println("\n👀 [Capteur " + location + "] : Mouvement détecté !");
        notifyObservers(true);
    }

    public void clear() {
        System.out.println("👌 [Capteur " + location + "] : Retour au calme.");
        notifyObservers(false);
    }
}