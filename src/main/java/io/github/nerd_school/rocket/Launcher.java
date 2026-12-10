package io.github.nerd_school.rocket;

import javax.swing.*;
import java.awt.*;

public class Launcher {
    // variables that get used throughout to calculate sizes of stuff
    public static final int WINDOW_WIDTH = 1600;
    public static final int WINDOW_HEIGHT = 900;

    public static void main (String[] args) {
        //creates a frame and sets it's properties
        JFrame frame = new JFrame("Swing project!!!!!");
        frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        frame.setLocation(0, 0);

        //tells the java program to exit when the graphics window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //put the panel on the frame and make it visible
        frame.setContentPane(new CustomJPanel());
        frame.setVisible(true);
    }
}
