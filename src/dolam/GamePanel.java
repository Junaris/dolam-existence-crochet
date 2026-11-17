package dolam;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel {
    private final Game game;
    private final BufferedImage canvas = new BufferedImage(Config.WIN_W,
        Config.WIN_H, BufferedImage.TYPE_INT_RGB);
    private long last = System.nanoTime();

    public GamePanel(Game game) {
        this.game = game;
        setPreferredSize(new Dimension(Config.WIN_W, Config.WIN_H));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                game.click(toGameX(e.getX()), toGameY(e.getY()));
            }
        });
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                game.key(e.getKeyCode());
            }
        });
        setFocusable(true);
        new Timer(1000 / Config.FPS, e -> tick()).start();
    }

    private void tick() {
        long now = System.nanoTime();
        double dt = Math.min((now - last) / 1e9, Config.MAX_DT);

        last = now;
        game.update(dt);
        repaint();
    }

    private double toGameX(int x) {
        return x * (double) Config.WIN_W / getWidth();
    }

    private double toGameY(int y) {
        return y * (double) Config.WIN_H / getHeight();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D cg = canvas.createGraphics();

        super.paintComponent(g);
        cg.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        cg.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
            RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        game.draw(cg);
        cg.dispose();
        g.drawImage(canvas, 0, 0, getWidth(), getHeight(), null);
    }
}
