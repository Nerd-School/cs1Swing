package io.github.nerd_school.rocket;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class Rocket {
    // starting bottom right going counterclockwise drawing SpaceX Starship V3
    public static final int[] shipXPoints = { 60,  60,  90,  90, 60,   60,   96,   96,   60,   51,   12,    0,  -12,  -51,  -60,  -96,  -96,  -60, -60, -90, -90, -60, -60};
    public static final int[] shipYPoints = {200, 165, 165, 110, 75, -125, -125, -175, -205, -230, -295, -300, -295, -230, -205, -175, -125, -125,  75, 110, 165, 165, 200};

    public static final int[] exhaustXPoints = { 50,  30,   0, -30, -50};
    public static final int[] exhaustYPoints = {200, 260, 285, 260, 200};

    private static final BufferedImage SPACEX_IMAGE = loadSpaceXImage();

    private static BufferedImage loadSpaceXImage() {
        String resourcePath = "/io/github/nerd_school/working_spacex.jpg";
        try (InputStream imageStream = Rocket.class.getResourceAsStream(resourcePath)) {
            if (imageStream == null) {
                throw new IllegalStateException("Rocket image resource not found: " + resourcePath);
            }

            BufferedImage image = ImageIO.read(imageStream);
            if (image == null) {
                throw new IllegalStateException("Rocket image resource is not a supported image: " + resourcePath);
            }
            return image;
        } catch (IOException e) {
            throw new IllegalStateException("Could not read rocket image resource: " + resourcePath, e);
        }
    }

    public static void drawShip(int x, int y, int width, int height, boolean on, String text, Graphics g) {
        // cast Graphics object to a Graphics2D object
        Graphics2D g2d = (Graphics2D) g;

        // make a set of points that can be modified by the position and scale
        int[] newShipXPoints = shipXPoints.clone();
        int[] newShipYPoints = shipYPoints.clone();
        int[] newExhaustXPoints = exhaustXPoints.clone();
        int[] newExhaustYPoints = exhaustYPoints.clone();

        // creates scale multipliers for the points
        double xScale = width/64.0;
        double yScale = height/100.0;

        for (int i = 0; i < exhaustXPoints.length; i++) {
            newExhaustXPoints[i] = (int) (newExhaustXPoints[i] * xScale) + x;
            newExhaustYPoints[i] = (int) (newExhaustYPoints[i] * yScale) + y;
        }

        // for every point in the ship change it by the scale then offset by the x and y
        for (int i = 0; i < shipXPoints.length; i++) {
            newShipXPoints[i] = (int) (newShipXPoints[i] * xScale) + x;
            newShipYPoints[i] = (int) (newShipYPoints[i] * yScale) + y;
        }

        g2d.setColor(Color.YELLOW);
        g2d.fillPolygon(newExhaustXPoints, newExhaustYPoints, newExhaustXPoints.length);
        // change pen color and draw it
        g2d.setColor(Color.BLACK);
        g2d.fillPolygon(newShipXPoints, newShipYPoints, newShipXPoints.length);

        AffineTransform originalTransform = g2d.getTransform();
        g2d.rotate(Math.toRadians(90), x, y);

        g2d.setColor(Color.WHITE);
        Font shipText = new Font("Serif", Font.BOLD, (int) (24 * xScale));
        g2d.setFont(shipText);
        g2d.drawString(text, x-((int) (120*xScale)), y-((int)(35*yScale)));

        g2d.drawImage(SPACEX_IMAGE, x- (int) (60*xScale), y- (int) (55*yScale), (int)(50 * xScale), (int)(50*yScale), null);

        g2d.setTransform(originalTransform);


    }

    // an overloaded method that uses the default scale
    public static void drawShip(int x, int y, Graphics g) {
        drawShip(x, y, 64, 100, true, "S42", g);
    }
    public static void drawShip(int x, int y, boolean on, Graphics g) {
        drawShip(x, y, 64, 100, on, "S42", g);
    }
    public static void drawShip(int x, int y, String text, Graphics g) { drawShip(x, y, 64, 100, true, text, g);}
    public static void drawShip(int x, int y, boolean on, String text, Graphics g) { drawShip(x, y, 64, 100, on, text, g);}


    // an overloaded method that accepts a scale instead of a width and height to keep the ratio the same
    public static void drawShip(int x, int y, double scale, Graphics g) {
        drawShip(x, y, (int) (64 * scale), (int) (100 * scale), true, "S42", g);
    }

    /* methods that might get used later to draw more rockets
    public static void drawBooster(int x, int y, int width, int height, Graphics g) {
        Graphics2D g2d = (Graphics2D) g;


    }
    public static void drawStarship(int x, int y, int width, int height, Graphics g) {
        Graphics2D g2d = (Graphics2D) g;


    }
     */
}
