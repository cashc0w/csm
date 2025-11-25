package com.example.demojavafx;

import javafx.scene.image.ImageView;

import javax.swing.*;
import java.awt.*;

public class FlagRisingAnimation2 extends JPanel {
    private int yPosition = 400; // Initial Y position of the image
    private Image image;

    public FlagRisingAnimation2() {
        // Load an image
        image = new ImageIcon("file:us.png").getImage();

        // Start a thread to "raise" the image
        Thread raiserThread = new Thread(() -> {
            while (yPosition > 0) { // Move upwards until it reaches the top
                yPosition -= 5; // Move the image upward
                repaint(); // Repaint the panel to reflect changes
                try {
                    Thread.sleep(50); // Control the speed of the animation
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        raiserThread.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            g.drawImage(image, 200, yPosition, this); // Draw the image at the current position
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Image Raiser");
        FlagRisingAnimation2 imageRaiser = new FlagRisingAnimation2();
        frame.add(imageRaiser);
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
