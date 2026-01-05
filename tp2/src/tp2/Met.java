package tp2;
// Classe abstraite représentant le composant de base
public abstract class Met {
    
    // Méthode abstraite pour le nom (utilisée par toString)
    public abstract String getNom();

    // Méthodes abstraites à implémenter par les feuilles (ingrédients) et le composite
    public abstract boolean estSucre();
    public abstract boolean estSale();
    public abstract double nombreDeCalories();

    // Logique dérivée : un met est sucré-salé s'il est les deux à la fois
    public boolean estSucreSale() {
        return estSucre() && estSale();
    }

    // Un met est diététique s'il fait moins de 200 calories [cite: 144]
    public boolean estDietetique() {
        return nombreDeCalories() < 200;
    }

    @Override
    public String toString() {
        return getNom();
    }
}
