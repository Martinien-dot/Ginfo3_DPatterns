package pkgListe;
class File extends MaListe {
    @Override
    public void push(int val) {
        liste.ajouterAlaFin(val); // FIFO
        notifierAllObs();
    }
    @Override
    public int pop() {
        ElementListe el = liste.supprimerPremier(); // FIFO
        notifierAllObs();
        return (el != null) ? el.valeur : -1;
    }
}