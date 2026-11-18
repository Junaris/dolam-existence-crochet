package dolam;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class RewardScene implements Scene {
    private final Game game;
    private double timer = 0;

    public RewardScene(Game game) {
        this.game = game;
    }

    @Override
    public void enter() {
        timer = 0;
    }

    @Override
    public void update(double dt) {
        timer += dt;
    }

    @Override
    public void draw(Graphics2D g) {
        BufferedImage full = game.hero.full;
        int x = (Config.WIN_W - full.getWidth()) / 2;

        game.drawWorld(g);
        Draw.dark(g);
        g.drawImage(full, x, Config.FULL_Y, null);
        g.setFont(game.titleFont);
        Draw.centeredText(g, "FIN DU JEU !", 580);
    }

    @Override
    public void click(double x, double y) {
        if (timer >= Config.REWARD_DELAY)
            game.setScene(Game.SceneId.PLAY);
    }
}
