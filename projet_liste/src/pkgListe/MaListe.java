package pkgListe;
// La classe centrale MaListe (Sujet + Adaptateur)
class MaListe extends Observe {
    protected Liste liste; // Composition : MaListe "a une" Liste
    protected IteratorMaListe iter;

    public MaListe() {
        this.liste = new Liste();
    }

    // Méthode helper pour l'itérateur et les stratégies
    public Liste getListeInterne() {
        return liste;
    }

    public void push(int val) {
        liste.ajouterAlaFin(val); // Comportement par défaut (File)
        notifierAllObs();
    }

    public int pop() {
        ElementListe el = liste.supprimerDernier();
        notifierAllObs();
        return (el != null) ? el.valeur : -1; // -1 ou exception si vide
    }

    public boolean estVide() {
        return liste.estVide();
    }

    public void afficher() {
        System.out.print("Liste : [ ");
        ElementListe temp = liste.getPremier();
        while (temp != null) {
            System.out.print(temp.valeur + " ");
            temp = temp.suivant;
        }
        System.out.println("]");
    }
}