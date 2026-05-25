package com.example.weatherproxy.service;

import com.example.weatherproxy.dto.WeatherResponse;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    private final RestTemplate restTemplate;
    
    //Replace with a free provider endpoint like OpenWeatherMap or WeatherAPI
    private final String API_URL = "http://api.openweathermap.org/data/2.5/weather?q={city}&appid={api_key}&units=metric";

    public WeatherService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // "weatherCache" is the name of the cache, and the key is the city name
    @Cacheable(value = "weatherCache", key = "#city")
    public WeatherResponse getWeather(String city){
        System.out.println("-----Cache Miss! Fetching fresh data from external api for:" + city + "---");

        String url = API_URL + city;

        return restTemplate.getForObject(url, WeatherResponse.class);
    }

}
