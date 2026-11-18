package dolam;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.geom.Rectangle2D;

public class PlayScene implements Scene {
    private final Game game;

    public PlayScene(Game game) {
        this.game = game;
    }

    private static double getSpeed(double playTime) {
        int level = (int) (playTime / Config.SPEED_STEP_TIME);

        return 1 + level * Config.SPEED_STEP;
    }

    @Override
    public void update(double dt) {
        game.playTime += dt;
        game.speed = getSpeed(game.playTime);
        game.background.update(dt * game.speed);
        game.player.update(dt);
        game.updatePoofs(dt);
        laserHits();
        for (Slime slime : game.slimes) {
            slime.update(dt * game.speed);
            checkContact(slime);
        }
    }

    private void checkContact(Slime slime) {
        Rectangle2D body = game.player.hitbox();

        if (!slime.touches(body))
            return;
        if (game.player.isFalling()
            && body.getMaxY() <= slime.top() + Config.STOMP_MARGIN) {
            game.kill(slime);
            game.player.bounce();
            return;
        }
        game.setScene(Game.SceneId.GAME_OVER);
    }

    private void laserHits() {
        Rectangle2D beam = game.player.beam();

        if (beam == null)
            return;
        for (Slime slime : game.slimes)
            if (beam.intersects(slime.box()))
                game.kill(slime);
    }

    @Override
    public void draw(Graphics2D g) {
        game.drawWorld(g);
        game.pauseBtn.draw(g);
    }

    @Override
    public void click(double x, double y) {
        if (game.pauseBtn.contains(x, y)) {
            game.setScene(Game.SceneId.PAUSE);
            return;
        }
        for (Slime slime : game.slimes)
            if (slime.box().contains(x, y))
                game.kill(slime);
        game.player.shoot();
    }

    @Override
    public void key(int code) {
        if (code == KeyEvent.VK_SPACE)
            game.player.jump();
    }
}
