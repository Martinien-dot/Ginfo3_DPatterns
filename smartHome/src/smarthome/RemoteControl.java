package smarthome;

import java.util.Stack;

public class RemoteControl {
    // Le bouton actuel (la commande chargée)
    private Command slot;
    
    // Historique pour les "Undo" multiples (Bonus !)
    private Stack<Command> history = new Stack<>();

    public void setCommand(Command command) {
        this.slot = command;
    }

    public void pressButton() {
        if (slot != null) {
            slot.execute();
            history.push(slot); // On mémorise l'action
        }
    }

    public void pressUndo() {
        if (!history.isEmpty()) {
            System.out.print("Running Undo... ");
            Command lastCommand = history.pop();
            lastCommand.undo();
        } else {
            System.out.println("Rien à annuler !");
        }
    }
}