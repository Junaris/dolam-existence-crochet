package dolam;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class Button {
    private final BufferedImage image;
    private final int x;
    private final int y;
    private final int w;
    private final int h;

    public Button(BufferedImage image, int x, int y, int w, int h) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    public boolean contains(double px, double py) {
        return px >= x && px < x + w && py >= y && py < y + h;
    }

    public void draw(Graphics2D g) {
        g.drawImage(image, x, y, w, h, null);
    }
}
