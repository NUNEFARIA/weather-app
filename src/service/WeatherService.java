package service;

import config.EnvConfig;
import model.WeatherDTO;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherService {
    
    private static final String API_KEY = EnvConfig.getApiKey();
    private static final String BASE_URL = "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/";
    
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
    public WeatherDTO searchWeather(String city) throws IOException, InterruptedException {
        
        // Validate city
        
        // Build URL
        String url = builderURL(city);
        
        // Create HttpClient
        HttpClient client = HttpClient.newHttpClient();
        
        // Create HttpRequest
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        
        // Send request
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());
        
        // Read JSON
        System.out.println(response.body());
        
        // Convert JSON with Jackson
        
        // Create WeatherDTO
        
        // Return WeatherDTO
        return null;
    }
}
