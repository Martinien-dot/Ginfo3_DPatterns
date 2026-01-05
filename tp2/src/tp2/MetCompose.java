package tp2;
import java.util.ArrayList;
import java.util.List;

public class MetCompose extends Met {
    private String nomPlat;
    private List<Met> ingredients = new ArrayList<>(); // [cite: 151]

    public MetCompose(String nomPlat) {
        this.nomPlat = nomPlat;
    }

    public void ajouterIngredient(Met met) {
        this.ingredients.add(met);
    }

    @Override
    public String getNom() {
        // La méthode toString renvoie la liste des ingrédients [cite: 149]
        StringBuilder sb = new StringBuilder(nomPlat + " composé de : [");
        for (int i = 0; i < ingredients.size(); i++) {
            sb.append(ingredients.get(i).toString());
            if (i < ingredients.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    @Override
    public boolean estSucre() {
        // Sucré si au moins un des éléments est sucré 
        for (Met m : ingredients) {
            if (m.estSucre()) return true;
        }
        return false;
    }

    @Override
    public boolean estSale() {
        // Salé si au moins un des éléments est salé 
        for (Met m : ingredients) {
            if (m.estSale()) return true;
        }
        return false;
    }

    @Override
    public double nombreDeCalories() {
        // Somme des calories
        double total = 0;
        for (Met m : ingredients) {
            total += m.nombreDeCalories();
        }
        return total;
    }
    
    // estSucreSale() et estDietetique() sont gérés par la classe parente Met
    // en utilisant les résultats de estSucre(), estSale() et nombreDeCalories() d'ici.
}
