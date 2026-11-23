package io.github.nerd_school.fall_festival;

import java.awt.*;
import static io.github.nerd_school.fall_festival.Launcher.*;

// a class to help draw thumbs of multiple orientations
public class Thumb {
    public static void drawThumb(Graphics2D g2d, boolean isRightThumb, int x, int y) {
        // builds the body of the thumbs up (the palm and 4 main fingers)
        g2d.setColor(Color.yellow);
        g2d.fillRect(x,y,(int) (WINDOW_WIDTH * 0.13) , (int) (WINDOW_HEIGHT * 0.28));

        // draws the actual thumb in the correct position relative to the body of the hand
        if (isRightThumb) {
            g2d.fillRect((int) (x), (int) (y - (WINDOW_HEIGHT * 0.16)), (int) (WINDOW_WIDTH * 0.05), (int) (WINDOW_HEIGHT * 0.16));
            drawFingers(g2d, x, y, isRightThumb);
        } else {
            g2d.fillRect((int) (x + WINDOW_WIDTH * 0.08), (int) (y - (WINDOW_HEIGHT * 0.16)), (int) (WINDOW_WIDTH * 0.05), (int) (WINDOW_HEIGHT * 0.16));
            drawFingers(g2d, x, y, isRightThumb);
        }
    }

    private static void drawFingers(Graphics2D g2d, int x, int y, Boolean isRightThumb) {
        g2d.setColor(Color.black);
        if (isRightThumb) {
            for (int i = 0; i < 4; i++) {
                int _y = (int) (y + (WINDOW_HEIGHT * (0.06 * i)) + WINDOW_HEIGHT * 0.05);
                g2d.drawLine((int) (x + WINDOW_WIDTH * 0.05), _y, (int) (x + WINDOW_WIDTH * 0.13), _y);
            }
        } else {
            for (int i = 0; i < 4; i++) {
                int _y = (int) (y + (WINDOW_HEIGHT * (0.06 * i)) + WINDOW_HEIGHT * 0.05);
                g2d.drawLine(x, _y, (int) (x + WINDOW_WIDTH * 0.08), _y);
            }
        }

    }
}
