package pkgListe;

// Décorateur Abstrait
abstract class DecoratorMaListe extends MaListe {
    protected MaListe listeDecoree; // Référence vers l'objet décoré

    public DecoratorMaListe(MaListe l) {
        this.listeDecoree = l;
        // Important : Le décorateur utilise la liste interne de l'objet décoré
        this.liste = l.getListeInterne(); 
    }

    // On délègue toutes les méthodes à l'objet décoré
    @Override
    public void push(int val) { listeDecoree.push(val); }
    
    @Override
    public int pop() { return listeDecoree.pop(); }
    
    @Override
    public boolean estVide() { return listeDecoree.estVide(); }
    
    @Override
    public void afficher() { listeDecoree.afficher(); }
    
    // Pour que les observateurs fonctionnent sur le décorateur, 
    // on doit aussi gérer les ajouts d'obs sur l'objet décoré
    @Override
    public void ajouterObs(Observateur obs) { listeDecoree.ajouterObs(obs); }
    
    public void decorer() {
        // Méthode générique du diagramme
    }
}



