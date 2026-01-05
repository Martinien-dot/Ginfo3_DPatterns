package tp2;
// Classe helper pour créer rapidement des ingrédients
abstract class Ingredient extends Met {
    private String nom;
    private double calories;
    private boolean sucre;
    private boolean sale;

    public Ingredient(String nom, double calories, boolean sucre, boolean sale) {
        this.nom = nom;
        this.calories = calories;
        this.sucre = sucre;
        this.sale = sale;
    }

    @Override
    public String getNom() { return nom; }
    @Override
    public boolean estSucre() { return sucre; }
    @Override
    public boolean estSale() { return sale; }
    @Override
    public double nombreDeCalories() { return calories; }
}

// --- Implémentation des classes concrètes demandées ---

class Sucre extends Ingredient { public Sucre() { super("Sucre", 50, true, false); } }
class Sel extends Ingredient { public Sel() { super("Sel", 0, false, true); } }
class Poire extends Ingredient { public Poire() { super("Poire", 60, true, false); } }
class Pomme extends Ingredient { public Pomme() { super("Pomme", 55, true, false); } }
class Framboise extends Ingredient { public Framboise() { super("Framboise", 30, true, false); } }
class Carotte extends Ingredient { public Carotte() { super("Carotte", 40, true, false); } } // Un peu sucré naturellement, mais considérons légume
class HaricotVert extends Ingredient { public HaricotVert() { super("Haricot Vert", 30, false, false); } }
class Veau extends Ingredient { public Veau() { super("Veau", 200, false, true); } } // Salé par préparation
class Boeuf extends Ingredient { public Boeuf() { super("Bœuf", 250, false, true); } }
class Chocolat extends Ingredient { public Chocolat() { super("Chocolat", 500, true, false); } }


