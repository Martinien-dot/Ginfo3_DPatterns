package smarthome;

// 1. L'interface Commande : Tout ordre doit savoir s'exécuter et s'annuler
public interface Command {
    void execute();
    void undo();
}

// 2. Commande pour ALLUMER n'importe quel appareil
class TurnOnCommand implements Command {
    private SmartDevice device;

    public TurnOnCommand(SmartDevice device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.turnOn();
    }

    @Override
    public void undo() {
        device.turnOff(); // L'inverse d'allumer, c'est éteindre
    }
}

// 3. Commande pour ÉTEINDRE n'importe quel appareil
class TurnOffCommand implements Command {
    private SmartDevice device;

    public TurnOffCommand(SmartDevice device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.turnOff();
    }

    @Override
    public void undo() {
        device.turnOn(); // L'inverse d'éteindre, c'est allumer
    }
}