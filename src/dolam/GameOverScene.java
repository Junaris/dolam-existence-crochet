package dolam;

import java.awt.Graphics2D;

public class GameOverScene implements Scene {
    private final Game game;
    private final Anim spin;

    public GameOverScene(Game game) {
        this.game = game;
        spin = new Anim(game.assets.spin, Config.SPIN_W, Config.SPIN_H,
            Config.SPIN_ORDER, 0.2);
    }

    @Override
    public void enter() {
        spin.reset();
    }

    @Override
    public void update(double dt) {
        spin.update(dt);
    }

    @Override
    public void draw(Graphics2D g) {
        game.drawWorld(g);
        Draw.dark(g);
        Draw.image(g, game.assets.oops, Config.OOPS_X, Config.OOPS_Y,
            Config.OOPS_SCALE);
        Draw.image(g, spin.current(), Config.SPIN_X, Config.SPIN_Y,
            Config.SPIN_SCALE);
        game.drawHud(g);
        game.replayBtn.draw(g);
        game.menuBtn.draw(g);
    }

    @Override
    public void click(double x, double y) {
        if (game.replayBtn.contains(x, y))
            game.start();
        else if (game.menuBtn.contains(x, y))
            game.setScene(Game.SceneId.MENU);
    }
}
