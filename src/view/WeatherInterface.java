package view;

import javax.swing.*;

public class WeatherInterface extends JFrame {

    // Constructor / Create the window
    public WeatherInterface() {
        
        // Window title
        setTitle("Weather APP");
        
        // Window size
        setSize(500,400);
        
        // Window default close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Window position
        setLocationRelativeTo(null);
        
        // Turn visible the window
        setVisible(true);
    }

}
