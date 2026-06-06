package service;

import config.EnvConfig;
import model.WeatherDTO;

public class WeatherService {
    
    private static final String API_KEY = EnvConfig.getApiKey();
    private static final String BASE_URL = "//weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/";
    
    // Build the URL
    private String builderURL(String city) {
        
        return BASE_URL +
                city + "/today?" +
                "key=" + API_KEY +
                "&include=current,days" +
                "&elements=temp,tempmax,tempmin,humidity,conditions,precip,windspeed,winddir" +
                "&unitGroup=metric&lang=pt";
        
    }
    
    // Search for weather in a specific city
    public WeatherDTO searchWeather(String city) {
        
        // Validate city
        
        // Build URL
        
        // Create HttpClient
        
        // Create HttpRequest
        
        // Send request
        
        // Read JSON
        
        // Convert JSON with Jackson
        
        // Create WeatherDTO
        
        // Return WeatherDTO
        
    }
}
