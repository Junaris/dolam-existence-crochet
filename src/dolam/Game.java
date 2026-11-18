package dolam;

import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

public class Game {
    public enum SceneId { MENU, SELECT, PLAY, PAUSE, GAME_OVER, REWARD }

    final Assets assets;
    final Background background;
    final Player player;
    final Hero[] heroes;
    Hero hero;
    final Slime[] slimes = new Slime[Config.NB_SLIMES];
    private final List<Poof> poofs = new ArrayList<>();
    final Font scoreFont;
    final Font titleFont;
    final Button pauseBtn;
    final Button resumeBtn;
    final Button replayBtn;
    final Button menuBtn;
    int score = 0;
    double speed = 1;
    double playTime = 0;
    private boolean fullSeen = false;
    private final Scene[] scenes;
    private SceneId current = SceneId.MENU;

    public Game(Assets assets) {
        this.assets = assets;
        background = new Background(assets.background);
        heroes = new Hero[] {Hero.crochet(assets), Hero.junaris(assets)};
        hero = heroes[0];
        player = new Player(hero);
        for (int i = 0; i < slimes.length; i++)
            slimes[i] = new Slime(assets.slimes, Config.WIN_W + i * Config.SLIME_GAP);
        scoreFont = assets.font.deriveFont(32f);
        titleFont = assets.font.deriveFont(64f);
        pauseBtn = new Button(assets.pause, Config.PAUSE_X, Config.PAUSE_Y,
            Config.PAUSE_SIZE, Config.PAUSE_SIZE);
        resumeBtn = topButton(assets.resume);
        replayBtn = topButton(assets.replay);
        menuBtn = new Button(assets.menuButton, Config.BTN_X,
            Config.BTN_BOTTOM_Y, Config.BTN_W, Config.BTN_H);
        scenes = new Scene[] {
            new MenuScene(this), new SelectScene(this), new PlayScene(this),
            new PauseScene(this),
            new GameOverScene(this), new RewardScene(this)
        };
    }

    private static Button topButton(java.awt.image.BufferedImage image) {
        return new Button(image, Config.BTN_X, Config.BTN_TOP_Y, Config.BTN_W,
            Config.BTN_H);
    }

    public void setScene(SceneId id) {
        current = id;
        scenes[id.ordinal()].enter();
    }

    public void update(double dt) {
        scenes[current.ordinal()].update(dt);
    }

    public void draw(Graphics2D g) {
        scenes[current.ordinal()].draw(g);
    }

    public void click(double x, double y) {
        scenes[current.ordinal()].click(x, y);
    }

    public void key(int code) {
        scenes[current.ordinal()].key(code);
    }

    /* Choisit le personnage joué (appelé par l'écran de choix). */
    public void selectHero(int index) {
        hero = heroes[index];
        player.setHero(hero);
    }

    public void start() {
        score = 0;
        speed = 1;
        playTime = 0;
        fullSeen = false;
        background.reset();
        player.reset();
        poofs.clear();
        for (int i = 0; i < slimes.length; i++)
            slimes[i].spawn(Config.WIN_W + i * Config.SLIME_GAP);
        setScene(SceneId.PLAY);
    }

    public void kill(Slime slime) {
        Poof poof = slime.makePoof(assets.poofs);
        int points = slime.kill();

        if (points == 0)
            return;
        score += points;
        poofs.add(poof);
        if (score >= fullScore() && !fullSeen) {
            fullSeen = true;
            setScene(SceneId.REWARD);
        }
    }

    private int fullScore() {
        return Config.REWARD_STEP * hero.icons.length;
    }

    private int rewardCount() {
        return Math.min(score / Config.REWARD_STEP, hero.icons.length);
    }

    public void updatePoofs(double dt) {
        poofs.removeIf(poof -> poof.update(dt));
    }

    public void drawWorld(Graphics2D g) {
        background.draw(g);
        for (Slime slime : slimes)
            slime.draw(g);
        for (Poof poof : poofs)
            poof.draw(g);
        player.draw(g);
        drawHud(g);
    }

    public void drawHud(Graphics2D g) {
        int x = Config.ICON_X;

        g.setFont(scoreFont);
        Draw.text(g, "SCORE : " + score, 20, 45);
        for (int i = 0; i < rewardCount(); i++) {
            g.drawImage(hero.icons[i], x, Config.ICON_Y, null);
            x += hero.icons[i].getWidth() + Config.ICON_GAP;
        }
    }
}
