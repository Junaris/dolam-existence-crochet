package dolam;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

public class Player {
    private static final double JUMP_PHASE = 150;

    private Hero hero;
    private Anim run;
    private Anim attack;
    private Anim jumpAnim;
    private boolean shooting = false;
    private double jumpY = 0;
    private double velocity = 0;

    public Player(Hero hero) {
        setHero(hero);
    }

    public void setHero(Hero hero) {
        this.hero = hero;
        run = new Anim(hero.run, hero.runW, Config.PLAYER_H, hero.runOrder,
            0.12);
        attack = new Anim(hero.attack, hero.attackW, Config.PLAYER_H, null,
            hero.attackDelay);
        jumpAnim = null;
        if (hero.jump != null)
            jumpAnim = new Anim(hero.jump, hero.jumpW, Config.PLAYER_H, null,
                1);
        reset();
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
        attack.reset();
    }

    public void update(double dt) {
        updateJump(dt);
        if (!shooting) {
            run.update(dt);
            return;
        }
        if (attack.update(dt))
            shooting = false;
    }

    public Rectangle2D beam() {
        int reach = hero.reach[attack.getStep()];

        if (!shooting || reach <= hero.beamStart)
            return null;
        return new Rectangle2D.Double(
            Config.PLAYER_X + hero.beamStart * Config.SCALE,
            Config.PLAYER_Y + jumpY + hero.beamTop * Config.SCALE,
            (reach - hero.beamStart) * Config.SCALE,
            hero.beamHeight * Config.SCALE);
    }

    public Rectangle2D hitbox() {
        return new Rectangle2D.Double(
            Config.PLAYER_X + Config.PLAYER_HIT_X * Config.SCALE,
            Config.PLAYER_Y + jumpY + Config.PLAYER_HIT_Y * Config.SCALE,
            Config.PLAYER_HIT_W * Config.SCALE,
            Config.PLAYER_HIT_H * Config.SCALE);
    }

    private int jumpFrame() {
        if (velocity < -JUMP_PHASE)
            return 0;
        if (velocity > JUMP_PHASE)
            return 2;
        return 1;
    }

    private BufferedImage currentImage() {
        if (shooting)
            return attack.current();
        if (jumpAnim != null && jumpY < 0)
            return jumpAnim.frame(jumpFrame());
        return run.current();
    }

    public void draw(Graphics2D g) {
        Draw.image(g, currentImage(), Config.PLAYER_X,
            Config.PLAYER_Y + jumpY, Config.SCALE);
    }
}
