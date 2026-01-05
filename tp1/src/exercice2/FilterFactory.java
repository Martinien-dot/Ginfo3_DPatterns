package exercice2;
import java.util.HashMap;
import java.util.Map;

public class FilterFactory {
    // Registre (Map) pour stocker les instances uniques et éviter les if/else
    private static final Map<String, Filter> registry = new HashMap<>();

    // Bloc statique pour initialiser le registre une seule fois
    static {
        registry.put("gray", new GrayFilter());
        registry.put("blur", new BlurFilter());
        registry.put("rotate", new RotateFilter());
    }

    public static Filter createFilter(String name) {
        Filter filter = registry.get(name);
        if (filter == null) {
            // Gestion d'erreur ou comportement par défaut
            throw new IllegalArgumentException("Filtre inconnu : " + name);
        }
        return filter;
    }
}
