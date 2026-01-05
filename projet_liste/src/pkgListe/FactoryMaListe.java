package pkgListe;

class FactoryMaListe {
    public MaListe getMaListe(String par) {
        if (par.equalsIgnoreCase("Pile")) {
            return new Pile();
        } else if (par.equalsIgnoreCase("File")) {
            return new File();
        } else {
            return new MaListe(); // Défaut
        }
    }
}