package exercice2;
import java.awt.image.BufferedImage;

public class TestEx2Q2 {
    public static void main(String[] args) {
        System.out.println("--- Test Q2 : Strategy Pattern ---");
        
        // Création d'une fausse image pour le test (100x100 noire)
        BufferedImage fakeImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        
        // Création manuelle des stratégies
        Filter blur = new BlurFilter();
        Filter gray = new GrayFilter();
        
        System.out.println("Application du filtre Blur...");
        try {
            BufferedImage result1 = blur.apply(fakeImage);
            System.out.println("[OK] Filtre Blur appliqué sans erreur.");
            
            System.out.println("Application du filtre Gray...");
            BufferedImage result2 = gray.apply(fakeImage);
            System.out.println("[OK] Filtre Gray appliqué sans erreur.");
            
        } catch (Exception e) {
            System.err.println("[ERREUR] Problème lors de l'application : " + e.getMessage());
        }
    }
}
