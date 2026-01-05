package exercice2;

import java.util.HashMap;
import java.util.Map;

// Implémentation standard de la fabrique
public class StandardFilterFactory implements IFilterFactory {
    
    // La Map sert de registre : elle associe un nom (String) à une instance de filtre (Filter)
    private Map<String, Filter> registry = new HashMap<>();

    // Le constructeur initialise la Map avec les filtres disponibles
    public StandardFilterFactory() {
        registry.put("gray", new GrayFilter());
        registry.put("blur", new BlurFilter());
        registry.put("rotate", new RotateFilter());
    }

    @Override
    public Filter createFilter(String name) {
        // On récupère le filtre correspondant au nom
        Filter filter = registry.get(name);
        
        // Sécurité : si le nom n'existe pas dans la map
        if (filter == null) {
            throw new IllegalArgumentException("Filtre inconnu : " + name);
        }
        
        return filter;
    }
}