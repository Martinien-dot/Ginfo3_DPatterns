package exercice1;

public class FileSystemTokenizer {
    // Instance unique statique
    private static FileSystemTokenizer instance;
    private String separator;

    // Constructeur PRIVÉ
    private FileSystemTokenizer() {
        // Logique de détection d'OS (comme Q3)
        String os = System.getProperty("os.name").toLowerCase();
        this.separator = os.contains("win") ? "\\" : "/";
    }

    // Point d'accès global synchronisé
    public static synchronized FileSystemTokenizer getInstance() {
        if (instance == null) {
            instance = new FileSystemTokenizer();
        }
        return instance;
    }

    public String[] tokenize(String path) {
        int lastIndex = path.lastIndexOf(separator);
        if (lastIndex == -1) return new String[]{null, path};
        return new String[]{path.substring(0, lastIndex), path.substring(lastIndex + 1)};
    }
}
