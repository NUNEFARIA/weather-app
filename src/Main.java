import service.WeatherService;
import view.WeatherInterface;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        
//        WeatherInterface weatherInterface = new WeatherInterface();
        WeatherService weatherService = new WeatherService();
        weatherService.searchWeather("Cascavel,BR");
    }
}