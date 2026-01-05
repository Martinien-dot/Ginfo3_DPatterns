package pkgListe;
// Observateur Concret : Produit
class ProduitListeObs implements Observateur {
    private MaListe listeObservee;

    public ProduitListeObs(MaListe l) {
        this.listeObservee = l;
    }

    @Override
    public void update() {
        if (listeObservee.estVide()) {
            System.out.println(">> [OBS] Produit : 0 (Liste vide)");
            return;
        }
        int produit = 1;
        IteratorMaListe it = new IteratorMaListe(listeObservee);
        while (it.hasNext()) {
            produit *= it.next().valeur;
        }
        System.out.println(">> [OBS] Nouveau Produit : " + produit);
    }
}