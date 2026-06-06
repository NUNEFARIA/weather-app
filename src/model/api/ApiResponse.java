package model.api;

import java.util.List;

public class ApiResponse {
    
    private CurrentConditions currentConditions;
    private List<Day> days;
    
    // Getters
    public CurrentConditions getCurrentConditions() {
        return currentConditions;
    }
    
    public List<Day> getDays() {
        return days;
    }
}
