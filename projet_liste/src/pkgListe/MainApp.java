package pkgListe;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== 1. Création via Factory (Pile) ===");
        FactoryMaListe factory = new FactoryMaListe();
        MaListe maListe = factory.getMaListe("Pile");

        System.out.println("=== 2. Ajout des Observateurs ===");
        maListe.ajouterObs(new SommeListeObs(maListe));
        maListe.ajouterObs(new ProduitListeObs(maListe));

        System.out.println("=== 3. Utilisation de base (Pile) ===");
        maListe.push(10);
        maListe.push(20);
        maListe.afficher(); // Devrait afficher 20 10 (LIFO)

        System.out.println("\n=== 4. Ajout du Décorateur 'Sans Doublons' ===");
        // On décore la liste existante
        MaListe listeUnique = new DecMaListeSansDoublons(maListe);
        
        listeUnique.push(20); // Doublon, devrait être ignoré
        listeUnique.push(5);  // Nouveau, OK
        listeUnique.afficher();

        System.out.println("\n=== 5. Ajout du Décorateur 'Trié' avec Stratégie ===");
        // On ajoute une couche de décoration supplémentaire
        MaListe listeTriee = new DecMaListeTriee(listeUnique, new StrategieTriInsertion());
        
        listeTriee.push(15); // Va ajouter 15, notifier, puis trier
        listeTriee.afficher(); // Devrait être trié : 5 10 15 20
        
        System.out.println("\n=== 6. Test Iterator ===");
        IteratorMaListe it = new IteratorMaListe(maListe); // Note: itère sur la liste physique sous-jacente
        while(it.hasNext()){
            System.out.print(" -> " + it.next().valeur);
        }
        System.out.println();
    }
}