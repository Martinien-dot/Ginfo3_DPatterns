package exercice1;
public class TestEx1Q3Q4 {
    public static void main(String[] args) {
        System.out.println("--- Test Q3 & Q4 : Tokenizer & Singleton ---");

        // 1. Test du Singleton
        FileSystemTokenizer t1 = FileSystemTokenizer.getInstance();
        FileSystemTokenizer t2 = FileSystemTokenizer.getInstance();

        System.out.println("t1 et t2 sont-ils le même objet ? " + (t1 == t2));
        if (t1 == t2) {
            System.out.println("[OK] Singleton validé.");
        } else {
            System.err.println("[ERREUR] Ce n'est pas un Singleton !");
        }

        // 2. Test du découpage
        String pathToCheck = "home/user/file"; // Adapter selon votre OS si besoin
        String[] parts = t1.tokenize(pathToCheck);
        
        System.out.println("Input: " + pathToCheck);
        System.out.println("Parent: " + parts[0]);
        System.out.println("Name: " + parts[1]);
    }
}

