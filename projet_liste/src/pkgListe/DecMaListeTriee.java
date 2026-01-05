package pkgListe;
// Décorateur 3 : Liste Triée (Utilise Strategy)
class DecMaListeTriee extends DecoratorMaListe {
    private StrategieTri strategie;

    public DecMaListeTriee(MaListe l, StrategieTri s) {
        super(l);
        this.strategie = s;
    }

    @Override
    public void push(int val) {
        super.push(val); // On ajoute
        trierListe(this.strategie); // Puis on trie immédiatement
    }

    public void trierListe(StrategieTri strategie) {
        this.strategie = strategie;
        strategie.trier(listeDecoree);
    }
}