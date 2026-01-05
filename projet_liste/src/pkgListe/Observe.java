package pkgListe;

import java.util.ArrayList;
import java.util.List;

// Classe Sujet (Observe)
abstract class Observe {
    private List<Observateur> observateurs = new ArrayList<>();

    public void ajouterObs(Observateur obs) {
        observateurs.add(obs);
    }

    public void supprimerObs(Observateur obs) {
        observateurs.remove(obs);
    }

    public void notifierAllObs() {
        for (Observateur obs : observateurs) {
            obs.update();
        }
    }
}