package exercice2;

import java.awt.image.BufferedImage;

public class GrayFilter implements Filter {
	
    @Override
    public BufferedImage apply(BufferedImage image) {
        return ImageOps.gray(image);
    }
}

