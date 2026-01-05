package pkgListe;
// Décorateur 2 : Sans Doublons
class DecMaListeSansDoublons extends DecoratorMaListe {
    public DecMaListeSansDoublons(MaListe l) { super(l); }

    @Override
    public void push(int val) {
        if (listeDecoree.getListeInterne().contient(val)) {
            System.out.println("Filter: Doublon " + val + " ignoré.");
        } else {
            super.push(val);
        }
    }
    
    public void eliminerDoublons() {
        // Logique de nettoyage existant
    }
}
