package dolam;

import java.awt.FontFormatException;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public final class Main {
    private static final String HELP = """
        USAGE
            make run   (ou: java -cp build dolam.Main [-h])

        DESCRIPTION
            Shoot the slimes before they reach Crochet!
            Blue = 1 pt, green = 3 pts, pink = 5 pts, yellow = 10 pts.
            Every 200 points you win a reward. The game gets faster every 20 s.

        USER INPUTS
            Left click      shoot the laser and kill the slime under the cursor
            Space           jump (land on a slime to squash it)
            Pause button    pause the game
            Close window    quit""";

    private Main() {
    }

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("-h")) {
            System.out.println(HELP);
            return;
        }
        try {
            Game game = new Game(new Assets());

            SwingUtilities.invokeLater(() -> openWindow(game));
        } catch (IOException | FontFormatException e) {
            System.err.println("dolam: could not load the game: "
                + e.getMessage());
            System.exit(84);
        }
    }

    private static void openWindow(Game game) {
        JFrame frame = new JFrame(Config.TITLE);
        GamePanel panel = new GamePanel(game);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setIconImage(game.assets.icon);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        panel.requestFocusInWindow();
    }
}
