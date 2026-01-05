package exercice1;
public class TestEx1Q2 {
    public static void main(String[] args) {
        System.out.println("--- Test Question 2 : Indépendance OS ---");
        
        String os = System.getProperty("os.name");
        String sep = System.getProperty("file.separator");
        
        System.out.println("OS détecté : " + os);
        System.out.println("Séparateur fichier du système : '" + sep + "'");
        
        // Test de création utilisant le séparateur du système actuel
        String testPath = "user" + sep + "docs" + sep + "rapport.txt";
        PathName p = PathName.valueOf(testPath);
        
        System.out.println("PathName créé avec succès : " + p.getPathName());
    }
}
