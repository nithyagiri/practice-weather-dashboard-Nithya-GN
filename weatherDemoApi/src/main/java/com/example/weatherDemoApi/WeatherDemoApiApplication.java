package com.example.weatherDemoApi;

import java.util.Scanner;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WeatherDemoApiApplication {

    // Your OpenWeatherMap API key
    private static final String API_KEY = "e369ecb88ea571bdc83863de0f49f15e";

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);       // Scanner to read user input
        RestTemplate restTemplate = new RestTemplate(); // For making HTTP requests
        ObjectMapper mapper = new ObjectMapper();       // For parsing JSON responses

        String[] cities = {"St.Louis", "Miami", "Dallas"}; // The 3 city options

        while (true) { // Infinite loop
            System.out.println("=== Weather Dashboard ===");

            // Display the 3 cities
            for (int i = 0; i < cities.length; i++) {
                System.out.println((i + 1) + ". " + cities[i]);
            }

            System.out.print("Select a city: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            // Only valid choices are 1, 2, or 3
            if (choice >= 1 && choice <= cities.length) {
                String city = cities[choice - 1];
                String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city
                        + "&units=metric&appid=" + API_KEY;

                try {
                    String response = restTemplate.getForObject(url, String.class);
                    JsonNode root = mapper.readTree(response);

                    double temp = root.path("main").path("temp").asDouble();
                    String description = root.path("weather").get(0).path("description").asText();
                    int humidity = root.path("main").path("humidity").asInt();

                    System.out.println("\nWeather for " + city + ":");
                    System.out.println("Temperature: " + temp + " °C");
                    System.out.println("Description: " + description);
                    System.out.println("Humidity: " + humidity + "%\n");

                } catch (Exception e) {
                    System.out.println("Error fetching weather for " + city);
                }

            } else {
                // If user enters anything besides 1-3
                System.out.println("Invalid input. Please enter 1, 2, or 3.\n");
            }
        }
    }
}
