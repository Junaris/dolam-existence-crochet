package dolam;

import java.awt.Graphics2D;

public interface Scene {
    default void enter() {
    }

    void update(double dt);

    void draw(Graphics2D g);

    void click(double x, double y);

    default void key(int code) {
    }
}
