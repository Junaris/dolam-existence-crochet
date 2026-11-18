package dolam;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.Random;

public class Slime {
    private interface Move {
        void apply(Slime s, double dt);
    }

    private static final Move[] MOVES = {
        (s, dt) -> s.walk(60, dt),
        (s, dt) -> s.walk(200, dt),
        (s, dt) -> {
            s.walk(80, dt);
            s.y = Config.GROUND_Y - (1 - Math.cos(s.time * 3)) * 20;
        },
        (s, dt) -> {
            s.walk(100, dt);
            s.y = Config.GROUND_Y - Math.abs(Math.sin(s.time * 4)) * 80;
        }
    };
    private static final Random RANDOM = new Random();

    private final BufferedImage[] sheets;
    private Anim anim;
    private double x;
    private double y;
    private double time;
    private int color;
    private boolean alive;

    public Slime(BufferedImage[] sheets, double startX) {
        this.sheets = sheets;
        spawn(startX);
    }

    private void walk(double speed, double dt) {
        x -= (Config.BG_SPEED + speed) * dt;
    }

    public static int randomGap() {
        return RANDOM.nextInt(Config.SLIME_GAP);
    }

    public void spawn(double startX) {
        color = chooseColor();
        anim = new Anim(sheets[color], Config.SLIME_W, Config.SLIME_H, null,
            0.15);
        x = startX;
        y = Config.GROUND_Y;
        time = 0;
        alive = true;
    }

    private static int chooseColor() {
        int roll = RANDOM.nextInt(100);
        int color = 0;

        while (color < Config.SPAWN_CHANCE.length - 1
            && roll >= Config.SPAWN_CHANCE[color]) {
            roll -= Config.SPAWN_CHANCE[color];
            color++;
        }
        return color;
    }

    public void update(double dt) {
        time += dt;
        MOVES[color].apply(this, dt);
        anim.update(dt);
        if (!alive || isOutOfScreen())
            spawn(Config.WIN_W + randomGap());
    }

    private boolean isOutOfScreen() {
        return x < -Config.SLIME_W * Config.SCALE;
    }

    public int kill() {
        if (!alive)
            return 0;
        alive = false;
        return Config.SLIME_POINTS[color];
    }

        /* Crée le nuage de mort, de la couleur du blob, à sa place. */
    public Poof makePoof(BufferedImage[] poofSheets) {
        return new Poof(poofSheets[color], x,
            y + Config.POOF_OFFSET_Y * Config.SCALE);
    }

    public boolean touches(Rectangle2D player) {
        return alive && hitbox().intersects(player);
    }

    public double top() {
        return hitbox().getY();
    }

    private Rectangle2D hitbox() {
        return new Rectangle2D.Double(
            x + Config.SLIME_HIT_X * Config.SCALE,
            y + Config.SLIME_HIT_Y * Config.SCALE,
            Config.SLIME_HIT_W * Config.SCALE,
            Config.SLIME_HIT_H * Config.SCALE);
    }

    public Rectangle2D box() {
        return new Rectangle2D.Double(x, y, Config.SLIME_W * Config.SCALE,
            Config.SLIME_H * Config.SCALE);
    }

    public void draw(Graphics2D g) {
        Draw.image(g, anim.current(), x, y, Config.SCALE);
    }
}
