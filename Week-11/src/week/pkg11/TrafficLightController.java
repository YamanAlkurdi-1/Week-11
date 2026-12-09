/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week.pkg11;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.Timer;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author LARTEK
 */

import javax.swing.*;
import java.awt.*;

public class TrafficLightController extends JFrame {

    public TrafficLightController() {

        setTitle("Traffic Light Controller");
        setSize(350, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        TrafficPanel panel = new TrafficPanel();

        JButton restartButton = new JButton("Restart");

        restartButton.addActionListener(e -> {
            panel.restart();
        });

        add(panel, BorderLayout.CENTER);
        add(restartButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    class TrafficPanel extends JPanel {

        int light = 0;
        int seconds = 0;

        Timer timer;

        TrafficPanel() {

            timer = new Timer(1000, e -> {

                seconds++;

                if (light == 0 && seconds == 10) {
                    light = 1;
                    seconds = 0;
                }
                else if (light == 1 && seconds == 3) {
                    light = 2;
                    seconds = 0;
                }
                else if (light == 2 && seconds == 7) {
                    light = 0;
                    seconds = 0;
                }

                repaint();
            });

            timer.start();
        }

        public void restart() {

            timer.stop();

            light = 0;
            seconds = 0;

            repaint();

            timer.restart();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;

            g2.setColor(Color.BLACK);
            g2.fillRoundRect(90, 30, 120, 300, 25, 25);

            g2.setFont(new Font("Arial", Font.BOLD, 18));

            if (light == 0) {
                g2.setColor(Color.RED);
            } else {
                g2.setColor(Color.RED.darker().darker());
            }

            g2.fillOval(115, 50, 70, 70);

            g2.setColor(Color.BLACK);
            g2.drawString("RED", 225, 85);

            if (light == 0) {
                g2.setColor(Color.RED);
                g2.drawString((10 - seconds) + " s", 225, 110);
            }

            if (light == 1) {
                g2.setColor(Color.YELLOW);
            } else {
                g2.setColor(Color.YELLOW.darker().darker());
            }

            g2.fillOval(115, 145, 70, 70);

            g2.setColor(Color.BLACK);
            g2.drawString("YELLOW", 225, 180);

            if (light == 1) {
                g2.setColor(Color.ORANGE);
                g2.drawString((3 - seconds) + " s", 225, 205);
            }

            if (light == 2) {
                g2.setColor(Color.GREEN);
            } else {
                g2.setColor(Color.GREEN.darker().darker());
            }

            g2.fillOval(115, 240, 70, 70);

            g2.setColor(Color.BLACK);
            g2.drawString("GREEN", 225, 275);

            if (light == 2) {
                g2.setColor(Color.GREEN);
                g2.drawString((7 - seconds) + " s", 225, 300);
            }
        }
    }

}