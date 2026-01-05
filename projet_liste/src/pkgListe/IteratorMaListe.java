package pkgListe;

// L'itérateur dédié à MaListe
class IteratorMaListe {
    private ElementListe courant;

    public IteratorMaListe(MaListe maListe) {
        // Accès au premier élément de la liste interne
        // Note: Cela suppose que MaListe donne accès à sa liste interne ou expose getPremier()
        // Pour respecter l'encapsulation stricte, MaListe devrait fournir l'itérateur.
        this.courant = maListe.getListeInterne().getPremier();
    }

    public boolean hasNext() {
        return courant != null;
    }

    public ElementListe next() {
        ElementListe temp = courant;
        courant = courant.suivant;
        return temp;
    }
}





