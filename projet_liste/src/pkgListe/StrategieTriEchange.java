package pkgListe;
class StrategieTriEchange implements StrategieTri {
    @Override
    public void trier(MaListe l) {
        System.out.println("-> Tri par Echange appliqué.");
        // Même logique de tri pour l'exemple, mais l'algo serait différent
        new StrategieTriInsertion().trier(l); 
    }
}