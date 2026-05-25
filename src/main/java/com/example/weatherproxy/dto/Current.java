package com.example.weatherproxy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Current {
    @JsonProperty("temp_c")
    private double tempC;
    private int humidity;
    private Condition condition;

    public double getTempC() { return tempC; }
    public void setTempC(double tempC) { this.tempC = tempC; }

    public int getHumidity() { return humidity; }
    public void setHumidity(int humidity) { this.humidity = humidity; }

    public Condition getCondition() { return condition; }
    
    
}
