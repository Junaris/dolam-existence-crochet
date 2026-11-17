package dolam;

import java.awt.Graphics2D;

public class PauseScene implements Scene {
    private final Game game;

    public PauseScene(Game game) {
        this.game = game;
    }

    @Override
    public void update(double dt) {
    }

    @Override
    public void draw(Graphics2D g) {
        game.drawWorld(g);
        Draw.dark(g);
        g.setFont(game.titleFont);
        Draw.centeredText(g, "PAUSE", 230);
        game.resumeBtn.draw(g);
        game.menuBtn.draw(g);
    }

    @Override
    public void click(double x, double y) {
        if (game.resumeBtn.contains(x, y))
            game.setScene(Game.SceneId.PLAY);
        else if (game.menuBtn.contains(x, y))
            game.setScene(Game.SceneId.MENU);
    }
}
