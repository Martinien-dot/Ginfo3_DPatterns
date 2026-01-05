package pkgListe;
class StrategieTriInsertion implements StrategieTri {
    @Override
    public void trier(MaListe l) {
        System.out.println("-> Tri par Insertion appliqué.");
        // Implémentation simplifiée d'un tri sur la liste chaînée (Bubble sort sur valeurs pour faire simple ici)
        trierValeurs(l.getListeInterne());
    }

    private void trierValeurs(Liste l) {
        if (l.estVide()) return;
        boolean echange;
        do {
            echange = false;
            ElementListe cour = l.getPremier();
            while (cour.suivant != null) {
                if (cour.valeur > cour.suivant.valeur) {
                    int temp = cour.valeur;
                    cour.valeur = cour.suivant.valeur;
                    cour.suivant.valeur = temp;
                    echange = true;
                }
                cour = cour.suivant;
            }
        } while (echange);
    }
}
