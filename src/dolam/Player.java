package dolam;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

public class Player {
    private final Anim run;
    private final Anim laser;
    private boolean shooting = false;
    private double jumpY = 0;
    private double velocity = 0;

    public Player(Assets assets) {
        run = new Anim(assets.run, Config.PLAYER_W, Config.PLAYER_H,
            Config.RUN_ORDER, 0.12);
        laser = new Anim(assets.laser, Config.LASER_W, Config.PLAYER_H,
            null, 0.08);
    }

    public void reset() {
        shooting = false;
        jumpY = 0;
        velocity = 0;
        run.reset();
    }

    public void jump() {
        if (jumpY < 0)
            return;
        velocity = -Config.JUMP_SPEED;
    }

    public void bounce() {
        velocity = -Config.BOUNCE_SPEED;
    }

    public boolean isFalling() {
        return velocity > 0;
    }

    private void updateJump(double dt) {
        velocity += Config.GRAVITY * dt;
        jumpY += velocity * dt;
        if (jumpY > 0) {
            jumpY = 0;
            velocity = 0;
        }
    }

    public void shoot() {
        if (shooting)
            return;
        shooting = true;
        laser.reset();
    }

    public void update(double dt) {
        updateJump(dt);
        if (!shooting) {
            run.update(dt);
            return;
        }
        if (laser.update(dt))
            shooting = false;
    }

    public Rectangle2D beam() {
        int reach = Config.LASER_REACH[laser.getStep()];

        if (!shooting)
            return null;
        return new Rectangle2D.Double(
            Config.PLAYER_X + Config.BEAM_START * Config.SCALE,
            Config.PLAYER_Y + jumpY + Config.BEAM_TOP * Config.SCALE,
            (reach - Config.BEAM_START) * Config.SCALE,
            Config.BEAM_HEIGHT * Config.SCALE);
    }

    public Rectangle2D hitbox() {
        return new Rectangle2D.Double(
            Config.PLAYER_X + Config.PLAYER_HIT_X * Config.SCALE,
            Config.PLAYER_Y + jumpY + Config.PLAYER_HIT_Y * Config.SCALE,
            Config.PLAYER_HIT_W * Config.SCALE,
            Config.PLAYER_HIT_H * Config.SCALE);
    }

    public void draw(Graphics2D g) {
        Anim current = shooting ? laser : run;

        Draw.image(g, current.current(), Config.PLAYER_X,
            Config.PLAYER_Y + jumpY, Config.SCALE);
    }
}
