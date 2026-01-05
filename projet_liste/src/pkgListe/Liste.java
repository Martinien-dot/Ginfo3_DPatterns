package pkgListe;
// La classe Liste existante (Liste chaînée classique)
class Liste {
    protected ElementListe premier;

    public Liste() {
        this.premier = null;
    }

    public boolean estVide() {
        return premier == null;
    }

    public void ajouterAuDebut(int val) {
        ElementListe nouveau = new ElementListe(val);
        nouveau.suivant = premier;
        premier = nouveau;
    }

    public void ajouterAlaFin(int val) {
        ElementListe nouveau = new ElementListe(val);
        if (premier == null) {
            premier = nouveau;
        } else {
            ElementListe temp = premier;
            while (temp.suivant != null) {
                temp = temp.suivant;
            }
            temp.suivant = nouveau;
        }
    }

    public boolean contient(int val) {
        ElementListe temp = premier;
        while (temp != null) {
            if (temp.valeur == val) return true;
            temp = temp.suivant;
        }
        return false;
    }

    public ElementListe getPremier() {
        return premier;
    }

    public ElementListe getDernier() {
        if (premier == null) return null;
        ElementListe temp = premier;
        while (temp.suivant != null) {
            temp = temp.suivant;
        }
        return temp;
    }

    public int getLongueur() {
        int count = 0;
        ElementListe temp = premier;
        while (temp != null) {
            count++;
            temp = temp.suivant;
        }
        return count;
    }

    public ElementListe supprimerPremier() {
        if (premier == null) return null;
        ElementListe temp = premier;
        premier = premier.suivant;
        return temp;
    }

    public ElementListe supprimerDernier() {
        if (premier == null) return null;
        if (premier.suivant == null) {
            ElementListe temp = premier;
            premier = null;
            return temp;
        }
        ElementListe temp = premier;
        while (temp.suivant.suivant != null) {
            temp = temp.suivant;
        }
        ElementListe dernier = temp.suivant;
        temp.suivant = null;
        return dernier;
    }
}