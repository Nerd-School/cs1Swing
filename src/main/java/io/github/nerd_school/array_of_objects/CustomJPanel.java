package io.github.nerd_school.array_of_objects;

import io.github.nerd_school.rocket.RObject;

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
//        drawShip(800, 450, g);
        System.out.println("hi");

        RObject[] rockets = new RObject[5];

        rockets[0] = new RObject(200, 450, 1.2, true, "S42", g);
        rockets[1] = new RObject(550, 450, 1, true, "S42", g);
        rockets[2] = new RObject(800, 450, .8, true, "S42", g);
        rockets[3] = new RObject(1000, 450, .55, true, "S42", g);
        rockets[4] = new RObject(1150, 450, 0.4, true, "S42", g);

        for (RObject rocket : rockets) {
            rocket.drawRocket(g);
        }

    }
}
