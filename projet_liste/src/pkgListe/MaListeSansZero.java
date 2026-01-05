package pkgListe;
// Décorateur 1 : Sans Zéro
class MaListeSansZero extends DecoratorMaListe {
    public MaListeSansZero(MaListe l) { super(l); }

    @Override
    public void push(int val) {
        if (val == 0) {
            System.out.println("Filter: Zéro ignoré.");
        } else {
            super.push(val);
        }
    }
    
    public void EliminerZero() {
        // Logique pour nettoyer une liste existante contenant des zéros
        // (Non implémenté en détail, parcourt la liste et retire les 0)
    }
}
