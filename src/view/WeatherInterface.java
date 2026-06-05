package view;

import javax.swing.*;
import java.awt.*;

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
        
        // Top panel
        JPanel topPanel = new JPanel();
        
        // Window layout
        setLayout(new BorderLayout());
        
        // Add label to top panel
        topPanel.add(new JLabel("Cidade:"));
        
        // User text field
        JTextField cityField = new JTextField(20);
        
        // Add user text field to top panel
        topPanel.add(cityField);
        
        // position top panel to window top
        add(topPanel,BorderLayout.NORTH);
        
    }

}
