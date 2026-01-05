package exercice2;
public class TestEx2Q3 {
    public static void main(String[] args) {
        System.out.println("--- Test Q3 : Factory Simple ---");
        
        try {
            Filter f = FilterFactory.createFilter("gray");
            System.out.println("[OK] Filtre 'gray' créé : " + f.getClass().getSimpleName());
            
            Filter f2 = FilterFactory.createFilter("rotate");
            System.out.println("[OK] Filtre 'rotate' créé : " + f2.getClass().getSimpleName());
            
        } catch (Exception e) {
            System.err.println("[ERREUR] " + e.getMessage());
        }
    }
}

