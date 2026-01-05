package tp2;
public class MetAllege extends MetDecorator {

    public MetAllege(Met metDecore) {
        super(metDecore);
    }

    @Override
    public String getNom() {
        // Embellir le nom [cite: 165]
        return metDecore.getNom() + " (Version Allégée)";
    }

    @Override
    public boolean estSucre() {
        return metDecore.estSucre();
    }

    @Override
    public boolean estSale() {
        return metDecore.estSale();
    }

    @Override
    public double nombreDeCalories() {
        // On pourrait réduire les calories artificiellement, ou garder les vraies
        // Pour l'exercice, gardons les vraies pour montrer le contraste avec estDietetique
        return metDecore.nombreDeCalories();
    }

    @Override
    public boolean estDietetique() {
        // Redéfinition : Le marketing dit que c'est TOUJOURS diététique [cite: 154, 163]
        return true; 
    }
}
