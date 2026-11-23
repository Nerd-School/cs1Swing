package io.github.nerd_school.fall_festival;

import java.awt.*;

import static io.github.nerd_school.fall_festival.Launcher.*;

// this class will draw faces
public class Face {
    public static void drawFace(Graphics2D g2d) {
        // draws the circle relative to window size
        g2d.setColor(Color.YELLOW);
        fillCircle(g2d, (int) (WINDOW_WIDTH * 0.5), (int) (WINDOW_HEIGHT * 0.42), (int) (WINDOW_WIDTH * 0.1));

        // draws the eyes 6% apart from center to center
        g2d.setColor(Color.BLACK);
        for (int i = 0; i <= 6; i+=6) {
            float scaleModifier = 0.47f + i * 0.01f;
            drawEye(g2d, (int) (WINDOW_WIDTH * scaleModifier));
        }

        // draws the mouth
        drawMouth(g2d);
    }

    // this method draws a circle from a center point
    private static void fillCircle(Graphics2D g2d, int x, int y, int radius) {

        g2d.fillOval(x-radius, y-radius, radius*2, radius*2);
    }

    // draws an eye with the right sizes
    private static void drawEye(Graphics2D g2d, int x) {
        fillCircle(g2d, x, (int) (WINDOW_HEIGHT * 0.4), (int) (WINDOW_WIDTH * 0.015));
    }

    // draws the arc correctly
    private static void drawMouth(Graphics2D g2d) {
        g2d.setStroke(new BasicStroke(5.0f));
        g2d.drawArc((int) (WINDOW_WIDTH * 0.45), (int) (WINDOW_HEIGHT * 0.4), (int) (WINDOW_WIDTH * 0.1), (int) (WINDOW_HEIGHT * 0.15), 0, -180);
    }
}
