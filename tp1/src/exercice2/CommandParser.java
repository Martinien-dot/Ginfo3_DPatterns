package exercice2;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommandParser {
    public static List<Filter> parseFilters(String filename) throws FileNotFoundException {
        List<Filter> filters = new ArrayList<>();
        Scanner scanner = new Scanner(new File(filename));
        
        while (scanner.hasNext()) {
            String token = scanner.next();
            // Utilisation de la Factory pour récupérer le filtre
            try {
                filters.add(FilterFactory.createFilter(token));
            } catch (IllegalArgumentException e) {
                System.err.println("Warning: " + e.getMessage());
            }
        }
        scanner.close();
        return filters;
    }
}
