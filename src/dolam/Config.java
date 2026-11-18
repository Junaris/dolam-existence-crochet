package dolam;

public final class Config {
    public static final String TITLE = "DOLAM EXISTENCE CROCHET";
    public static final int WIN_W = 800;
    public static final int WIN_H = 600;
    public static final int FPS = 60;
    public static final double MAX_DT = 0.1;
    public static final double SCALE = 4.0;

    public static final double BG_SCALE = 2.1;
    public static final double BG_SPEED = 120.0;

    public static final int PLAYER_W = 29;
    public static final int PLAYER_H = 48;
    public static final double PLAYER_X = 130;
    public static final double PLAYER_Y = 190;
    public static final int[] RUN_ORDER = {0, 1, 2, 1, 3, 1, 4, 1};
    public static final double JUMP_SPEED = 650;
    public static final double GRAVITY = 1700;
    public static final double BOUNCE_SPEED = 450;
    public static final int STOMP_MARGIN = 40;
    public static final int PLAYER_HIT_X = 11;
    public static final int PLAYER_HIT_Y = 20;
    public static final int PLAYER_HIT_W = 10;
    public static final int PLAYER_HIT_H = 22;

    public static final int LASER_W = 88;
    public static final int[] LASER_REACH = {47, 49, 85, 49, 47};
    public static final int BEAM_START = 26;
    public static final int BEAM_TOP = 19;
    public static final int BEAM_HEIGHT = 21;

    public static final int SLIME_W = 32;
    public static final int SLIME_H = 48;
    public static final int NB_SLIMES = 2;
    public static final int SLIME_GAP = 450;
    public static final double GROUND_Y = 215;
    public static final int SLIME_HIT_X = 7;
    public static final int SLIME_HIT_Y = 14;
    public static final int SLIME_HIT_W = 18;
    public static final int SLIME_HIT_H = 22;
    public static final int POOF_SIZE = 32;
    public static final double POOF_DELAY = 0.06;
    public static final int POOF_OFFSET_Y = 9;
    public static final int[] SPAWN_CHANCE = {73, 5, 20, 2};
    public static final int[] SLIME_POINTS = {1, 5, 3, 10};

    public static final double SPEED_STEP_TIME = 20.0;
    public static final double SPEED_STEP = 0.25;

    public static final double START_X = 195;
    public static final double START_Y = 200;
    public static final double START_SCALE = 10;

    public static final int BTN_X = 270;
    public static final int BTN_W = 260;
    public static final int BTN_H = 64;
    public static final int BTN_TOP_Y = 360;
    public static final int BTN_BOTTOM_Y = 440;
    public static final int PAUSE_SIZE = 60;
    public static final int PAUSE_X = WIN_W - PAUSE_SIZE - 15;
    public static final int PAUSE_Y = 15;

    public static final double OOPS_X = 280;
    public static final double OOPS_Y = 0;
    public static final double OOPS_SCALE = 2.5;

    public static final int SPIN_W = 288;
    public static final int SPIN_H = 384;
    public static final int[] SPIN_ORDER = {2, 3, 0, 1};
    public static final double SPIN_X = 346;
    public static final double SPIN_Y = 205;
    public static final double SPIN_SCALE = 0.375;

    public static final int REWARD_STEP = 200;
    public static final int ICON_SIZE = 48;
    public static final int ICON_X = 20;
    public static final int ICON_Y = 60;
    public static final int ICON_GAP = 50;
    public static final int FULL_H = 500;
    public static final int FULL_Y = 10;
    public static final double REWARD_DELAY = 1.0;

    private Config() {
    }
}
