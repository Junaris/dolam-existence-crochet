package dolam;

import java.awt.Graphics2D;

public class MenuScene implements Scene {
    private final Game game;
    private final Button start;

    public MenuScene(Game game) {
        this.game = game;
        int w = (int) (game.assets.start.getWidth() * Config.START_SCALE);
        int h = (int) (game.assets.start.getHeight() * Config.START_SCALE);

        start = new Button(game.assets.start, (int) Config.START_X,
            (int) Config.START_Y, w, h);
    }

    @Override
    public void update(double dt) {
    }

    @Override
    public void draw(Graphics2D g) {
        g.drawImage(game.assets.menu, 0, 0, null);
        start.draw(g);
    }

    @Override
    public void click(double x, double y) {
        if (start.contains(x, y))
            game.setScene(Game.SceneId.SELECT);
    }
}
