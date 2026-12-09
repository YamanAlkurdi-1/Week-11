/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week.pkg11;

import javax.swing.SwingUtilities;

/**
 *
 * @author LARTEK
 */
public class Week11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
           SwingUtilities.invokeLater(() -> {
            new TrafficLightController();
        });
    }
    
}
