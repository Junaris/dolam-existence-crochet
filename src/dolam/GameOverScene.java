package dolam;

import java.awt.Graphics2D;

public class GameOverScene implements Scene {
    private final Game game;
    private Anim spin;

    public GameOverScene(Game game) {
        this.game = game;
    }

    /* On refabrique la perso qui tourne : celle qu'on jouait. */
    @Override
    public void enter() {
        Hero hero = game.hero;

        spin = new Anim(hero.spin, hero.spinW, hero.spinH, hero.spinOrder,
            0.2);
    }

    @Override
    public void update(double dt) {
        spin.update(dt);
    }

    private double spinX() {
        double width = game.hero.spinW * game.hero.spinScale;

        return (Config.WIN_W - width) / 2;
    }

    @Override
    public void draw(Graphics2D g) {
        game.drawWorld(g);
        Draw.dark(g);
        Draw.image(g, game.assets.oops, Config.OOPS_X, Config.OOPS_Y,
            Config.OOPS_SCALE);
        Draw.image(g, spin.current(), spinX(), Config.SPIN_Y,
            game.hero.spinScale);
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
