package io.github.nerd_school.rocket;

import java.awt.*;

public class RObject extends Rocket {
    private int x;
    private int y;
    private int width;
    private int height;
    private boolean boosting;
    private String sideText;

    private Graphics g;

    private int ySpeed;

    private int yAcceleration;

    public RObject(int x, int y, int width, int height, boolean on, String text, Graphics g) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.boosting = on;
        this.sideText = text;
        this.g = g;
    }

    public RObject(int x, int y, double scale, boolean on, String text, Graphics g) {
        this.x = x;
        this.y = y;
        this.width = (int) (64*scale);
        this.height = (int) (100*scale);
        this.boosting = on;
        this.sideText = text;
        this.g = g;
        ySpeed = 1;
        yAcceleration = 0;
    }

    public void drawRocket() {
        drawShip(x, y, width, height, boosting, sideText, g);
    }

    public void move() {
        if (y > -height*1.2) {
            ySpeed += yAcceleration;
            y-=ySpeed;
        } else {
            // makes it loop when not commented
//            y = 600 + (int) (0.5 * height);
        }
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getYSpeed() {
        return ySpeed;
    }

    public void setYSpeed(int ySpeed) {
        this.ySpeed = ySpeed;
    }

    public int getYAcceleration() {
        return yAcceleration;
    }

    public void setYAcceleration(int yAcceleration) {
        this.yAcceleration = yAcceleration;
    }
}
