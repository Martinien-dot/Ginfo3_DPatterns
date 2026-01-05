package exercice2;

import java.awt.image.BufferedImage;

public class BlurFilter implements Filter {
    @Override
    public BufferedImage apply(BufferedImage image) {
        return ImageOps.blur(image);
    }
}

