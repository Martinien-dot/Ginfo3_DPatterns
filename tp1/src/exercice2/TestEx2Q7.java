package exercice2;
import java.util.List;
import java.io.File;public class TestEx2Q7 {
    public static void main(String[] args) {
        System.out.println("--- Test Q7 : Abstract Factory ---");
        
        // On instancie la fabrique concrète via son interface
        IFilterFactory factory = new StandardFilterFactory();
        
        Filter f = factory.createFilter("blur");
        System.out.println("Filtre créé via l'interface Factory : " + f.getClass().getSimpleName());
        
        if (f instanceof BlurFilter) {
            System.out.println("[OK] Le type concret est correct.");
        }
    }
}
