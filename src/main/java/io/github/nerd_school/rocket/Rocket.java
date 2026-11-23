package io.github.nerd_school.rocket;

import javax.swing.*;
import java.awt.*;

public class Rocket {
    // starting bottom right going counterclockwise drawing SpaceX Starship V3
    public static final int[] shipXPoints = { 60,  60,  90,  90, 60,   60,   96,   96,   60,   51,   12,    0,  -12,  -51,  -60,  -96,  -96,  -60, -60, -90, -90, -60, -60};
    public static final int[] shipYPoints = {200, 165, 165, 110, 75, -125, -125, -175, -205, -230, -295, -300, -295, -230, -205, -175, -125, -125,  75, 110, 165, 165, 200};

    public static void drawShip(int x, int y, int width, int height, Graphics g) {
        // cast Graphics object to a Graphics2D object
        Graphics2D g2d = (Graphics2D) g;

        // make a set of points that can be modified by the position and scale
        int[] newShipXPoints = shipXPoints;
        int[] newShipYPoints = shipYPoints;

        // creates scale multipliers for the points
        double xScale = width/64.0;
        double yScale = height/100.0;

        // for every point in the ship change it by the scale then offset by the x and y
        for (int i = 0; i < shipXPoints.length; i++) {
            newShipXPoints[i] = (int) (newShipXPoints[i] * xScale) + x;
            newShipYPoints[i] = (int) (newShipYPoints[i] * yScale) + y;
        }

        // change pen color and draw it
        g2d.setColor(Color.BLACK);
        g2d.fillPolygon(newShipXPoints, newShipYPoints, newShipXPoints.length);
    }

    // an overloaded method that uses the default scale
    public static void drawShip(int x, int y, Graphics g) {
        drawShip(x, y, 64, 100, g);
    }

    // an overloaded method that accepts a scale instead of a width and height to keep the ratio the same
    public static void drawShip(int x, int y, double scale, Graphics g) {
        drawShip(x, y, (int) (64 * scale), (int) (100 * scale), g);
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
