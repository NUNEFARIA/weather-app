package view;

import javax.swing.*;
import java.awt.*;

public class WeatherInterface extends JFrame {
    
    private JTextField cityField;
    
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
        
        // Window layout
        setLayout(new BorderLayout());
        
        // Top panel
        JPanel topPanel = new JPanel();
        
        // Add label to top panel
        topPanel.add(new JLabel("Cidade:"));
        
        // User text field
        cityField = new JTextField(20);
        
        // Add user text field to top panel
        topPanel.add(cityField);
        
        // Search button
        JButton searchButton = new JButton("Buscar");
        topPanel.add(searchButton);
        
        // position top panel to window top
        add(topPanel,BorderLayout.NORTH);
        
        // Turn visible the window
        setVisible(true);
    }

}
