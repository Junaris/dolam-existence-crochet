package dolam;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

/* Le petit nuage qui apparaît quand un blob meurt. Il disparaît tout seul. */
public class Poof {
    private final Anim anim;
    private double x;
    private final double y;

    public Poof(BufferedImage sheet, double x, double y) {
        anim = new Anim(sheet, Config.POOF_SIZE, Config.POOF_SIZE, null,
            Config.POOF_DELAY);
        this.x = x;
        this.y = y;
    }

    /* Glisse avec le sol. Renvoie true quand l'animation est finie. */
    public boolean update(double dt) {
        x -= Config.BG_SPEED * dt;
        return anim.update(dt);
    }

    public void draw(Graphics2D g) {
        Draw.image(g, anim.current(), x, y, Config.SCALE);
    }
}
