/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bouncingtextapplet;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class BouncingTextApplet extends Applet implements Runnable {
    private Thread animationThread;
    private int xPosition = 0;
    private int yPosition;
    private final String displayText = "The Applet Archaeologist";
    private int direction = 1; // 1 for right, -1 for left
    private final int speed = 2;
    
    @Override
    public void init() {
        // Set applet size and background color
        setSize(400, 200);
        setBackground(Color.BLACK);
        
        // Calculate initial y position (center vertically)
        yPosition = getHeight() / 2;
    }
    
    @Override
    public void start() {
        // Create and start the animation thread
        if (animationThread == null) {
            animationThread = new Thread(this);
            animationThread.start();
        }
    }
    
    @Override
    public void stop() {
        // Stop the animation thread
        if (animationThread != null) {
            animationThread = null;
        }
    }
    
    @Override
    public void run() {
        Thread currentThread = Thread.currentThread();
        
        // Animation loop
        while (currentThread == animationThread) {
            // Update x position
            xPosition += (speed * direction);
            
            // Check for collision with right edge
            if (xPosition >= getWidth() - 150) { // 150 is approximate text width
                direction = -1; // Reverse direction to left
            }
            // Check for collision with left edge
            if (xPosition <= 0) {
                direction = 1; // Reverse direction to right
            }
            
            // Request repaint
            repaint();
            
            // Sleep for 100 milliseconds
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Animation thread interrupted");
            }
        }
    }
    
    @Override
    public void paint(Graphics g) {
        // Set text color and font
        g.setColor(Color.GREEN);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        
        // Draw the bouncing text
        g.drawString(displayText, xPosition, yPosition);
        
        // Draw some additional info
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Java Applet - Deprecated Technology", 10, getHeight() - 20);
    }
}