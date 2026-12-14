package io.github.nerd_school.animation;

//required import statements
import io.github.nerd_school.rocket.RObject;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
//TODO: Change the name of the class from AnimationShell to the name of your class
public class AnimationShell extends JPanel {

	//TODO: set the initial width and height of your image
	private static final int WIDTH = 600;
	private static final int HEIGHT = 600;

	//required global variables
	private BufferedImage image;
	private Graphics g;
	private Timer timer;
	private RObject rocket;

	//Constructor required by BufferedImage
	public AnimationShell() {
		//set up Buffered Image and Graphics objects
		image =  new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
		g = image.getGraphics();

		Graphics2D g2d = (Graphics2D) g;

		System.out.println("g = " + g + "\ng2d = " + g2d);

		rocket = new RObject(300, 500, 0.3, true, "S42", g);


		//set up and start the Timer
		timer = new Timer(10, new TimerListener());
		timer.start();

	}
	
	//TimerListener class that is called repeatedly by the timer
	private class TimerListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
//			rocket.setYSpeed(rocket.getYSpeed() + rocket.getYAcceleration());
//
//			rocket.setY(rocket.getY() + rocket.getYSpeed());

			g.setColor(Color.BLUE);
			g.fillRect(0,0,WIDTH, HEIGHT);

			rocket.move();

			rocket.drawRocket();
			
			repaint(); //leave this alone, it MUST  be the last thing in this method
		}
		
	}

	//do not modify this
	public void paintComponent(Graphics g) {
		g.drawImage(image, 0, 0, getWidth(), getHeight(), null);
	}

	//main method with standard graphics code
	public static void main(String[] args) {
		JFrame frame = new JFrame("Animation Shell");
		frame.setSize(WIDTH, HEIGHT);
		frame.setLocation(0, 0);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setContentPane(new AnimationShell()); //TODO: Change this to the name of your class!
		frame.setVisible(true);
	}

}
