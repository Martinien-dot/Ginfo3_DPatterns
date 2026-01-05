package exercice2;
import java.awt.image.BufferedImage;

// Interface commune (Strategy)
public interface Filter {
    BufferedImage apply(BufferedImage image);
}

// Implémentations concrètes utilisant ImageOps
