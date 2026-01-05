package exercice3;
public class TestEx3 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Test Ex 3 : Horloge Singleton ---");
        
        // 1. Test Unicité
        SystemClock c1 = SystemClock.getInstance();
        SystemClock c2 = SystemClock.getInstance();
        
        System.out.println("c1 == c2 ? " + (c1 == c2));
        if (c1 != c2) {
            System.err.println("[ERREUR] Singleton non respecté !");
            return;
        }
        
        // 2. Test Heure
        int time1 = c1.getTime();
        System.out.println("Heure actuelle (UNIX timestamp) : " + time1);
        
        System.out.println("Attente de 2 secondes...");
        Thread.sleep(2000);
        
        int time2 = c2.getTime(); // On utilise c2 pour prouver que c'est le même objet
        System.out.println("Heure après attente : " + time2);
        
        if (time2 >= time1 + 2) {
            System.out.println("[OK] L'horloge avance correctement.");
        } else {
            System.err.println("[ATTENTION] L'horloge semble figée ou l'attente a échoué.");
        }
    }
}
