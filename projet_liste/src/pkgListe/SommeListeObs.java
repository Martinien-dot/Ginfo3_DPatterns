package pkgListe;
// Observateur Concret : Somme
class SommeListeObs implements Observateur {
    private MaListe listeObservee;

    public SommeListeObs(MaListe l) {
        this.listeObservee = l;
    }

    @Override
    public void update() {
        int somme = 0;
        // On utilise l'itérateur pour parcourir sans violer l'encapsulation
        IteratorMaListe it = new IteratorMaListe(listeObservee); 
        while (it.hasNext()) {
            somme += it.next().valeur;
        }
        System.out.println(">> [OBS] Nouvelle Somme : " + somme);
    }
}