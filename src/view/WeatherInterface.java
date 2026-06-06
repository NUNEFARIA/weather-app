package view;

import javax.swing.*;
import java.awt.*;

import model.WeatherDTO;
import service.WeatherService;

public class WeatherInterface extends JFrame {
    
    // User text field
    private JTextField cityField;
    
    // Weather search service
    private WeatherService weatherService;
    
    // Output labels
    private JLabel temperatureLabel;
    private JLabel maxTemperatureLabel;
    private JLabel minTemperatureLabel;
    private JLabel humidityLabel;
    private JLabel conditionsLabel;
    private JLabel precipitationLabel;
    private JLabel windSpeedLabel;
    private JLabel windDirectionLabel;
    
    // Constructor / Create the window
    public WeatherInterface() {
        
        // init Weather search service
        weatherService = new WeatherService();
        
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
        
        // Add label to the top panel
        topPanel.add(new JLabel("Cidade:"));
        
        // sized text field
        cityField = new JTextField(20);
        
        // Add user text field to the top panel
        topPanel.add(cityField);
        
        // Search button
        JButton searchButton = new JButton("Buscar");
        
        searchButton.addActionListener(e -> searchWeather());
        topPanel.add(searchButton);
        
        // position top panel to the window top
        add(topPanel,BorderLayout.NORTH);
        
        // Results panel
        JPanel resultsPanel = new JPanel();
        
        // Results panel layout
        resultsPanel.setLayout(new GridLayout(8, 1));
        
        // Init labels
        temperatureLabel = new JLabel("Temperatura: --");
        maxTemperatureLabel = new JLabel("Máxima: --");
        minTemperatureLabel = new JLabel("Mínima: --");
        humidityLabel = new JLabel("Umidade: --");
        conditionsLabel = new JLabel("Condição: --");
        precipitationLabel = new JLabel("Precipitação: --");
        windSpeedLabel = new JLabel("Velocidade do vento: --");
        windDirectionLabel = new JLabel("Direção do vento: --");
        
        // Add labels to the results panel
        resultsPanel.add(temperatureLabel);
        resultsPanel.add(maxTemperatureLabel);
        resultsPanel.add(minTemperatureLabel);
        resultsPanel.add(humidityLabel);
        resultsPanel.add(conditionsLabel);
        resultsPanel.add(precipitationLabel);
        resultsPanel.add(windSpeedLabel);
        resultsPanel.add(windDirectionLabel);
        
        // Add results panel to the window center
        add(resultsPanel, BorderLayout.CENTER);
        
        // Turn visible the window
        setVisible(true);
    }
    
    // Search the Weather
    private void searchWeather() {
        
        // Try capture the city message
        try {
            
            // capture city
            String city = cityField.getText();
            
            // Search city weather
            WeatherDTO weatherDTO = weatherService.searchWeather(city);
            
            // Update weather labels
            updateWeather(weatherDTO);
        
        } catch (Exception e) {
            
            // Show error message
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    // Update weather labels operation
    private void updateWeather(WeatherDTO weather) {
        
        temperatureLabel.setText(
                "Temperatura: "
                        + weather.getTemperature()
                        + " °C"
        );
        
        maxTemperatureLabel.setText(
                "Máxima: "
                        + weather.getMaxTemperature()
                        + " °C"
        );
        
        minTemperatureLabel.setText(
                "Mínima: "
                        + weather.getMinTemperature()
                        + " °C"
        );
        
        humidityLabel.setText(
                "Umidade: "
                        + weather.getHumidity()
                        + " %"
        );
        
        conditionsLabel.setText(
                "Condição: "
                        + weather.getConditions()
        );
        
        precipitationLabel.setText(
                "Precipitação: "
                        + weather.getPrecipitation()
                        + " mm"
        );
        
        windSpeedLabel.setText(
                "Velocidade do vento: "
                        + weather.getWindSpeed()
                        + " km/h"
        );
        
        windDirectionLabel.setText(
                "Direção do vento: "
                        + weather.getWindDirection()
        );
        
        
    }
}
