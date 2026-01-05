package exercice2;
public class TestEx2Q4Q5 {
    public static void main(String[] args) {
        System.out.println("--- Test Q4 & Q5 : Flyweight & Map ---");
        
        Filter f1 = FilterFactory.createFilter("gray");
        Filter f2 = FilterFactory.createFilter("gray");
        
        System.out.println("Demande 1 (gray) : " + f1);
        System.out.println("Demande 2 (gray) : " + f2);
        
        // Vérification d'identité mémoire (==)
        if (f1 == f2) {
            System.out.println("[OK] Les instances sont identiques (mémoire économisée).");
        } else {
            System.err.println("[ERREUR] Les instances sont différentes (pas de cache/flyweight).");
        }
    }
}

