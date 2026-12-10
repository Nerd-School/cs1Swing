package io.github.nerd_school.rocket;

import java.awt.*;

public class RObject extends Rocket {
    private int x;
    private int y;
    private int width;
    private int height;
    private boolean boosting;
    private String sideText;
    public RObject(int x, int y, int width, int height, boolean on, String text, Graphics g) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.boosting = on;
        this.sideText = text;
    }

    public RObject(int x, int y, double scale, boolean on, String text, Graphics g) {
        this.x = x;
        this.y = y;
        this.width = (int) (64*scale);
        this.height = (int) (100*scale);
        this.boosting = on;
        this.sideText = text;
    }

    public void drawRocket(Graphics g) {
        drawShip(x, y, width, height, boosting, sideText, g);
    }
}
