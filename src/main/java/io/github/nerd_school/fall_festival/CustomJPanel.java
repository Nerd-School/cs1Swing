package io.github.nerd_school.fall_festival;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static io.github.nerd_school.fall_festival.Launcher.WINDOW_HEIGHT;
import static io.github.nerd_school.fall_festival.Launcher.WINDOW_WIDTH;

public class CustomJPanel extends JPanel {

    BufferedImage image;

    private final int[] speechBubblePointsX = {375, 500, 600};
    private final int[] speechBubblePointsY = {325, 265, 400};


    public CustomJPanel() {
        try {
            image = ImageIO.read(new File("src/main/resources/picture.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void paintComponent (Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        // Enable antialiasing for smoother rendering defaults
//        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // draws the background image of me
        drawImage(g2d);
        // draws the face including the circle, eyes, and mouth
        Face.drawFace(g2d);
        // draws the thumb on the left side
        Thumb.drawThumb(g2d, false,260,650);
        // draws the thumb on the right side
        Thumb.drawThumb(g2d, true,1100,620);
        // draws the speech bubble and its text
        drawSpeechBubble(g2d);

        drawArt(g2d);
    }


    private void drawImage(Graphics2D g2d) {
        // first checks if the image is not loaded properly
        if (image != null) {
                float ratio = (float) 9/16;
                float height = ratio * WINDOW_WIDTH;
                int intHeight = (int) height;
                System.out.println("ratio="+ratio);
                System.out.println("height: " + height);
                g2d.drawImage(image, 0,0,WINDOW_WIDTH, intHeight, null);

        }
    }

    private void drawSpeechBubble(Graphics2D g2d) {
        g2d.setColor(Color.white);
        // draws the connecting arrow to the mouth
        g2d.fillPolygon(speechBubblePointsX, speechBubblePointsY, speechBubblePointsX.length);
        // draws the bubble body
        g2d.fillOval(75, 50, 500, 350);
        // draws the text of the bubble
        g2d.setColor(Color.black);
        Font myFont = new Font("Arial", Font.BOLD, 35);
        g2d.setFont(myFont);
        g2d.drawString("i kant do art", 220, 240);
    }

    private void drawArt(Graphics2D g2d) {
        g2d.setColor(new Color(201, 187, 144));
        g2d.fillRect((int) (WINDOW_WIDTH * 0.7),(int) (WINDOW_HEIGHT * 0.1), (int) (WINDOW_WIDTH * 0.2),(int) (WINDOW_HEIGHT * 0.4));

        g2d.setColor(new Color(223, 22, 22));
        g2d.setStroke(new BasicStroke(7.0f));
        g2d.drawOval((int)(WINDOW_WIDTH * 0.72), (int)(WINDOW_HEIGHT * 0.12), (int)(WINDOW_WIDTH * 0.07),(int) (WINDOW_WIDTH * 0.07));

        g2d.setFont(new Font("Arial", Font.BOLD, 80));
        g2d.drawString("D", (int)(WINDOW_WIDTH * 0.738), (int)(WINDOW_HEIGHT * 0.215));

        drawStickFigure(g2d);

    }

    private void drawStickFigure(Graphics2D g2d) {
        // head
        g2d.drawOval((int) (WINDOW_WIDTH * 0.8), (int) (WINDOW_HEIGHT * 0.2), (int)(WINDOW_WIDTH * 0.05), (int)(WINDOW_WIDTH * 0.05));
        // body
        g2d.drawLine((int) (WINDOW_WIDTH * 0.825), (int) (WINDOW_HEIGHT * 0.29), (int)  (WINDOW_WIDTH * 0.825), (int) (WINDOW_HEIGHT * 0.38) );
        // legs
        g2d.drawLine((int) (WINDOW_WIDTH * 0.825), (int) (WINDOW_HEIGHT * 0.38), (int) (WINDOW_WIDTH * 0.8), (int) (WINDOW_HEIGHT * 0.43));
        g2d.drawLine((int) (WINDOW_WIDTH * 0.825), (int) (WINDOW_HEIGHT * 0.38), (int) (WINDOW_WIDTH * 0.85), (int) (WINDOW_HEIGHT * 0.43));
        // arms
        g2d.drawLine((int) (WINDOW_WIDTH * 0.825), (int) (WINDOW_HEIGHT * 0.32), (int) (WINDOW_WIDTH * 0.79), (int) (WINDOW_HEIGHT * 0.3));
        g2d.drawLine((int) (WINDOW_WIDTH * 0.825), (int) (WINDOW_HEIGHT * 0.32), (int) (WINDOW_WIDTH * 0.86), (int) (WINDOW_HEIGHT * 0.3));

    }

}
