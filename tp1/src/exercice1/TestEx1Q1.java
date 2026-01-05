package exercice1;
public class TestEx1Q1 {
    public static void main(String[] args) {
        System.out.println("--- Test Question 1 : Création PathName ---");
        
        // Supposons un chemin style Unix pour ce test simple
        String inputPath = "/usr/bin/java";
        PathName path = PathName.valueOf(inputPath);
        
        System.out.println("Chemin complet reconstruit : " + path.getPathName());
        System.out.println("Nom local : " + path.getLocalName());
        
        if (path.getDirectory() != null) {
            System.out.println("Parent immédiat : " + path.getDirectory().getLocalName());
        }
    }
}
