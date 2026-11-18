package dolam;

import java.awt.image.BufferedImage;

public class Hero {
    final String name;
    final BufferedImage run;
    final int runW;
    final int[] runOrder;
    final BufferedImage jump;
    final int jumpW;
    final BufferedImage attack;
    final int attackW;
    final double attackDelay;
    final int[] reach;
    final int beamStart;
    final int beamTop;
    final int beamHeight;
    final BufferedImage spin;
    final int spinW;
    final int spinH;
    final int[] spinOrder;
    final double spinScale;
    BufferedImage[] icons;
    BufferedImage full;

    private Hero(String name, BufferedImage run, int runW, int[] runOrder,
        BufferedImage jump, int jumpW, BufferedImage attack, int attackW,
        double attackDelay, int[] reach, int beamStart, int beamTop,
        int beamHeight, BufferedImage spin, int spinW, int spinH,
        int[] spinOrder, double spinScale) {
        this.name = name;
        this.run = run;
        this.runW = runW;
        this.runOrder = runOrder;
        this.jump = jump;
        this.jumpW = jumpW;
        this.attack = attack;
        this.attackW = attackW;
        this.attackDelay = attackDelay;
        this.reach = reach;
        this.beamStart = beamStart;
        this.beamTop = beamTop;
        this.beamHeight = beamHeight;
        this.spin = spin;
        this.spinW = spinW;
        this.spinH = spinH;
        this.spinOrder = spinOrder;
        this.spinScale = spinScale;
    }

    private Hero rewards(BufferedImage[] icons, BufferedImage full) {
        this.icons = icons;
        this.full = full;
        return this;
    }

    public static Hero crochet(Assets a) {
        return new Hero("CROCHET",
            a.run, 29, new int[] {0, 1, 2, 1, 3, 1, 4, 1},
            null, 0,
            a.laser, 88, 0.08, new int[] {47, 49, 85, 49, 47}, 26, 19, 21,
            a.spin, 288, 384, new int[] {2, 3, 0, 1}, 0.375)
            .rewards(a.crochetIcons, a.crochetFull);
    }

    public static Hero junaris(Assets a) {
        return new Hero("JUNARIS",
            a.junarisRun, 32, new int[] {0, 1, 2, 1},
            a.junarisJump, 34,
            a.junarisSpell, 110, 0.07,
            new int[] {0, 0, 0, 59, 81, 103, 103, 103, 83}, 24, 12, 24,
            a.junarisSpin, 32, 48, null, 3.0)
            .rewards(a.junarisIcons, a.junarisFull);
    }
}
