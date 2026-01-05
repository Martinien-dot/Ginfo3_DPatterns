package exercice2;

import java.awt.image.BufferedImage;

public class RotateFilter implements Filter {
    @Override
    public BufferedImage apply(BufferedImage image) {
        return ImageOps.rotate(image); // par défaut PI/6 selon ImageOps
    }
}
