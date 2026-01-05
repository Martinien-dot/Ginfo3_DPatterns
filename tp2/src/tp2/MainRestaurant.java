package tp2;
public class MainRestaurant {
    public static void main(String[] args) {
        System.out.println("=== 1. Test des Ingrédients Simples ===");
        Met pomme = new Pomme();
        Met boeuf = new Boeuf();
        
        afficherDetails(pomme);
        afficherDetails(boeuf);

        System.out.println("\n=== 2. Test du Pattern Composite (Plats Composés) ===");
        
        // Création d'un Bœuf Carottes [cite: 148]
        MetCompose boeufCarottes = new MetCompose("Bœuf aux Carottes");
        boeufCarottes.ajouterIngredient(new Boeuf());
        boeufCarottes.ajouterIngredient(new Carotte());
        boeufCarottes.ajouterIngredient(new Sel()); // Ajout de sel
        
        afficherDetails(boeufCarottes);

        // Création d'un dessert : Poire Belle Hélène
        MetCompose dessert = new MetCompose("Poire Belle Hélène");
        dessert.ajouterIngredient(new Poire());
        dessert.ajouterIngredient(new Chocolat());
        // Met composé de mets composés [cite: 152]
        // Imaginons une assiette gourmande qui contient la poire belle hélène + une framboise
        MetCompose assietteGourmande = new MetCompose("Assiette Gourmande");
        assietteGourmande.ajouterIngredient(dessert);
        assietteGourmande.ajouterIngredient(new Framboise());

        afficherDetails(assietteGourmande);

        System.out.println("\n=== 3. Test du Pattern Decorator (Mets Allégés) ===");
        
        // Le Bœuf Carottes est lourd (Boeuf 250 + Carotte 40 + Sel 0 = 290 Cal > 200)
        // Donc estDietetique() devrait renvoyer false.
        System.out.println("--- Avant décorateur (Version Normale) ---");
        System.out.println("Est diététique ? " + boeufCarottes.estDietetique());

        // On applique le décorateur
        Met boeufAllege = new MetAllege(boeufCarottes);

        System.out.println("--- Après décorateur (Version Allégée) ---");
        afficherDetails(boeufAllege);
    }

    // Méthode utilitaire pour afficher les infos
    public static void afficherDetails(Met m) {
        System.out.println("Nom : " + m.toString());
        System.out.println(" - Calories : " + m.nombreDeCalories());
        System.out.println(" - Sucré : " + m.estSucre());
        System.out.println(" - Salé : " + m.estSale());
        System.out.println(" - Sucré-Salé : " + m.estSucreSale());
        System.out.println(" - Diététique (<200 cal) : " + (m.estDietetique() ? "OUI" : "NON"));
    }
}
