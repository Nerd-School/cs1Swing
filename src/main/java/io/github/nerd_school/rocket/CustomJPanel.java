package io.github.nerd_school.rocket;

import static io.github.nerd_school.rocket.Rocket.*;

import javax.swing.*;
import java.awt.*;

public class CustomJPanel extends JPanel {

    @Override
    public void paintComponent (Graphics g) {
        super.paintComponent(g);

        // 3 ways of making the same rocket using the overloaded method
//        drawShip(800, 450, 1, g);
//        drawShip(800, 450, 64, 90, g);
        drawShip(800, 450, g);

    }
}
