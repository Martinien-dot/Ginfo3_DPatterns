package pkgListe;
// Sous-classes spécifiques (Pile et File)
class Pile extends MaListe {
    @Override
    public void push(int val) {
        liste.ajouterAuDebut(val); // LIFO
        notifierAllObs();
    }
    @Override
    public int pop() {
        ElementListe el = liste.supprimerPremier(); // LIFO
        notifierAllObs();
        return (el != null) ? el.valeur : -1;
    }
}