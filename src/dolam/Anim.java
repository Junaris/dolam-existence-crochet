package dolam;

import java.awt.image.BufferedImage;

public class Anim {
    private final BufferedImage[] frames;
    private final int[] order;
    private final double delay;
    private double timer = 0;
    private int step = 0;

    public Anim(BufferedImage sheet, int frameW, int frameH, int[] order,
        double delay) {
        int count = sheet.getWidth() / frameW;

        frames = new BufferedImage[count];
        for (int i = 0; i < count; i++)
            frames[i] = sheet.getSubimage(i * frameW, 0, frameW, frameH);
        this.order = order;
        this.delay = delay;
    }

    public boolean update(double dt) {
        timer += dt;
        if (timer < delay)
            return false;
        timer = 0;
        step = (step + 1) % nbSteps();
        return step == 0;
    }

    public void reset() {
        step = 0;
        timer = 0;
    }

    public int getStep() {
        return step;
    }

    /* Une case précise de la planche (pour le saut, choisi à la main). */
    public BufferedImage frame(int index) {
        return frames[index];
    }

    public BufferedImage current() {
        if (order == null)
            return frames[step];
        return frames[order[step]];
    }

    private int nbSteps() {
        if (order == null)
            return frames.length;
        return order.length;
    }
}
