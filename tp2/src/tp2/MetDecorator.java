package tp2;
// Décorateur
public abstract class MetDecorator extends Met {
    protected Met metDecore;

    public MetDecorator(Met metDecore) {
        this.metDecore = metDecore;
    }
}

// Décorateur Concret : Met Allégé
