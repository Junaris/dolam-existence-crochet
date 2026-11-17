package dolam;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public final class Draw {
    private static final int OUTLINE = 3;

    private Draw() {
    }

    public static void image(Graphics2D g, BufferedImage img, double x,
        double y, double scale) {
        int w = (int) (img.getWidth() * scale);
        int h = (int) (img.getHeight() * scale);

        g.drawImage(img, (int) x, (int) y, w, h, null);
    }

    public static void text(Graphics2D g, String str, int x, int y) {
        g.setColor(Color.BLACK);
        for (int dx = -OUTLINE; dx <= OUTLINE; dx += OUTLINE)
            for (int dy = -OUTLINE; dy <= OUTLINE; dy += OUTLINE)
                g.drawString(str, x + dx, y + dy);
        g.setColor(Color.WHITE);
        g.drawString(str, x, y);
    }

    public static void centeredText(Graphics2D g, String str, int y) {
        FontMetrics metrics = g.getFontMetrics();
        int x = (Config.WIN_W - metrics.stringWidth(str)) / 2;

        text(g, str, x, y);
    }

    public static void dark(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 160));
        g.fillRect(0, 0, Config.WIN_W, Config.WIN_H);
    }
}
