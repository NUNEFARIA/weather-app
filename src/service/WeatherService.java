package service;

import config.EnvConfig;
import model.WeatherDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.api.ApiResponse;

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
        if(city == null || city.isBlank()) {
            throw new IllegalArgumentException(
                    "Digite uma cidade."
            );
        }
        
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
        
        // Valid if city exist wos found
        if (response.statusCode() != 200) {
            throw new RuntimeException(
                    "Cidade não encontrada."
            );
        }
        
        // Read JSON
        ObjectMapper mapper = new ObjectMapper();
        ApiResponse apiResponse = mapper.readValue(
                response.body(),
                ApiResponse.class
        );
        System.out.println(
                apiResponse
                        .getCurrentConditions()
                        .getTemp()
        );
        
        // Convert JSON with Jackson
        
        // Create WeatherDTO
        
        // Return WeatherDTO
        return null;
    }
}
