package dolam;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Assets {
    private static final String JUNARIS = "content/Personnages/junaris/";

    public final BufferedImage background;
    public final BufferedImage run;
    public final BufferedImage laser;
    public final BufferedImage spin;
    public final BufferedImage junarisRun;
    public final BufferedImage junarisJump;
    public final BufferedImage junarisSpell;
    public final BufferedImage junarisSpin;
    public final BufferedImage[] slimes = new BufferedImage[4];
    public final BufferedImage[] poofs = new BufferedImage[4];
    public final BufferedImage menu;
    public final BufferedImage start;
    public final BufferedImage oops;
    public final BufferedImage pause;
    public final BufferedImage resume;
    public final BufferedImage replay;
    public final BufferedImage menuButton;
    public final BufferedImage[] crochetIcons;
    public final BufferedImage crochetFull;
    public final BufferedImage[] junarisIcons;
    public final BufferedImage junarisFull;
    public final BufferedImage icon;
    public final Font font;

    public Assets() throws IOException, FontFormatException {
        background = load("content/F10.png");
        run = load("content/Personnages/run.png");
        laser = load("content/Personnages/laser.png");
        spin = load("content/Personnages/sprite_0.png");
        junarisRun = load(JUNARIS + "junaris_run.png");
        junarisJump = load(JUNARIS + "junaris_special.png");
        junarisSpell = load(JUNARIS + "junaris_spell.png");
        junarisSpin = load(JUNARIS + "junaris_spin.png");
        for (int i = 0; i < slimes.length; i++) {
            slimes[i] = load("content/Bots/SLIMES" + i + ".png");
            poofs[i] = load("content/Bots/POOF" + i + ".png");
        }
        menu = load("content/header_home.png");
        start = load("content/START.png");
        oops = load("content/oops.png");
        pause = load("content/buttons/pause.png");
        resume = load("content/buttons/resume.png");
        replay = load("content/buttons/replay.png");
        menuButton = load("content/buttons/menu.png");
        crochetIcons = new BufferedImage[] {
            resize(load("content/Beer-1.png.png"), Config.ICON_SIZE),
            resize(load("content/Beer-2.png.png"), Config.ICON_SIZE),
            resize(load("content/emote.png"), Config.ICON_SIZE)
        };
        crochetFull = resize(load("content/CROCHET.jpg"), Config.FULL_H);
        junarisIcons = new BufferedImage[] {
            resize(load(JUNARIS + "junaris_coins.png"), Config.ICON_SIZE),
            resize(load(JUNARIS + "junaris_parrot.png"), Config.ICON_SIZE),
            resize(load(JUNARIS + "junaris_emote.png"), Config.ICON_SIZE)
        };
        junarisFull = resize(load(JUNARIS + "junaris_full.jpg"), Config.FULL_H);
        icon = load("content/icon.png");
        font = Font.createFont(Font.TRUETYPE_FONT, new File("content/font.ttf"));
    }

    private static BufferedImage load(String path) throws IOException {
        BufferedImage image = ImageIO.read(new File(path));

        if (image == null)
            throw new IOException("cannot read " + path);
        return image;
    }

    private static BufferedImage resize(BufferedImage src, int height) {
        int width = src.getWidth() * height / src.getHeight();
        BufferedImage out = new BufferedImage(width, height,
            BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();

        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.drawImage(src, 0, 0, width, height, null);
        g.dispose();
        return out;
    }
}
