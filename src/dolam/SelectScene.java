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

    private final Game game;
    private final Anim[] previews;

    public SelectScene(Game game) {
        this.game = game;
        previews = new Anim[game.heroes.length];
        for (int i = 0; i < previews.length; i++) {
            Hero hero = game.heroes[i];
            previews[i] = new Anim(hero.run, hero.runW, Config.PLAYER_H,
                hero.runOrder, 0.12);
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
        Draw.centeredText(g, "CHOISIS TA PERSO", 100);
        for (int i = 0; i < previews.length; i++)
            drawCard(g, i);
    }

    private void drawCard(Graphics2D g, int i) {
        int x = cardX(i);
        double imgW = game.heroes[i].runW * Config.SCALE;
        FontMetrics metrics;

        g.setColor(new Color(240, 228, 205, 220));
        g.fillRoundRect(x, CARD_Y, CARD_W, CARD_H, 24, 24);
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(4));
        g.drawRoundRect(x, CARD_Y, CARD_W, CARD_H, 24, 24);
        Draw.image(g, previews[i].current(), x + (CARD_W - imgW) / 2,
            CARD_Y + 30, Config.SCALE);
        g.setFont(game.scoreFont);
        metrics = g.getFontMetrics();
        Draw.text(g, game.heroes[i].name,
            x + (CARD_W - metrics.stringWidth(game.heroes[i].name)) / 2,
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
