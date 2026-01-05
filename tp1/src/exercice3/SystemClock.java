package exercice3;
public class SystemClock {
    // 1. Variable statique pour stocker l'instance unique
    private static SystemClock instance;

    // 2. Constructeur privé pour empêcher l'instanciation externe
    private SystemClock() {
        // Initialisation si nécessaire
    }

    // 3. Méthode d'accès globale (Thread-safe avec synchronized)
    public static synchronized SystemClock getInstance() {
        if (instance == null) {
            instance = new SystemClock();
        }
        return instance;
    }

    // 4. Méthode métier
    public int getTime() {
        // System.currentTimeMillis() renvoie des millisecondes (long)
        // On divise par 1000 pour avoir des secondes et on cast en int
        return (int) (System.currentTimeMillis() / 1000L);
    }
}

