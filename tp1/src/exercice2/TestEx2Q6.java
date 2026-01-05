package exercice2;
import java.util.List;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TestEx2Q6 {
    public static void main(String[] args) throws IOException {
        System.out.println("--- Test Q6 : Scanner Parsing ---");
        
        // 1. Créer un fichier temporaire pour le test
        String filename = "test_filters.txt";
        FileWriter writer = new FileWriter(filename);
        writer.write("gray\nrotate\nblur");
        writer.close();
        
        // 2. Tester le parser
        try {
            System.out.println("Lecture du fichier " + filename + "...");
            List<Filter> filters = CommandParser.parseFilters(filename);
            
            System.out.println("Nombre de filtres trouvés : " + filters.size());
            for (Filter f : filters) {
                System.out.println(" - Filtre prêt : " + f.getClass().getSimpleName());
            }
            
            if (filters.size() == 3) System.out.println("[OK] Parsing correct.");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Nettoyage
        new File(filename).delete();
    }
}
