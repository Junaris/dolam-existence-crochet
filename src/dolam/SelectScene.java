package dolam;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;

public class SelectScene implements Scene {
    private static final int CARD_W = 240;
    private static final int CARD_H = 320;
    private static final int CARD_Y = 140;
    private static final int GAP = 60;
    private static final double SPIN_DELAY = 0.5;
    private static final double ZOOM = 1.3;

    private final Game game;
    private final Anim[] previews;

    public SelectScene(Game game) {
        this.game = game;
        previews = new Anim[game.heroes.length];
        for (int i = 0; i < previews.length; i++) {
            Hero hero = game.heroes[i];
            previews[i] = new Anim(hero.spin, hero.spinW, hero.spinH,
                hero.spinOrder, SPIN_DELAY);
        }
    }

    private int cardX(int i) {
        int total = previews.length * CARD_W + (previews.length - 1) * GAP;

        return (Config.WIN_W - total) / 2 + i * (CARD_W + GAP);
    }

    @Override
    public void update(double dt) {
        for (Anim preview : previews)
            preview.update(dt);
    }

    @Override
    public void draw(Graphics2D g) {
        g.drawImage(game.assets.menu, 0, 0, null);
        Draw.dark(g);
        g.setFont(game.titleFont.deriveFont(48f));
        Draw.centeredText(g, "CHOSE YOUR CHARACTER", 100);
        for (int i = 0; i < previews.length; i++)
            drawCard(g, i);
    }

    private void drawCard(Graphics2D g, int i) {
        int x = cardX(i);
        Hero hero = game.heroes[i];
        double scale = hero.spinScale * ZOOM;
        double imgW = hero.spinW * scale;
        FontMetrics metrics;

        g.setColor(new Color(240, 228, 205, 220));
        g.fillRoundRect(x, CARD_Y, CARD_W, CARD_H, 24, 24);
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(4));
        g.drawRoundRect(x, CARD_Y, CARD_W, CARD_H, 24, 24);
        Draw.image(g, previews[i].current(), x + (CARD_W - imgW) / 2,
            CARD_Y + 30, scale);
        g.setFont(game.scoreFont);
        metrics = g.getFontMetrics();
        Draw.text(g, hero.name,
            x + (CARD_W - metrics.stringWidth(hero.name)) / 2,
            CARD_Y + CARD_H - 30);
    }

    @Override
    public void click(double x, double y) {
        for (int i = 0; i < previews.length; i++) {
            if (x >= cardX(i) && x < cardX(i) + CARD_W && y >= CARD_Y
                && y < CARD_Y + CARD_H) {
                game.selectHero(i);
                game.start();
                return;
            }
        }
    }
}
