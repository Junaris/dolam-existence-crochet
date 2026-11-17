package dolam;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class Background {
    private final BufferedImage image;
    private final double width;
    private double x = 0;

    public Background(BufferedImage image) {
        this.image = image;
        this.width = image.getWidth() * Config.BG_SCALE;
    }

    public void reset() {
        x = 0;
    }

    public void update(double dt) {
        x -= Config.BG_SPEED * dt;
        if (x <= -width)
            x += width;
    }

    public void draw(Graphics2D g) {
        Draw.image(g, image, x, 0, Config.BG_SCALE);
        Draw.image(g, image, x + width, 0, Config.BG_SCALE);
    }
}
