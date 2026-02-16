package com.example.weatherDemoApi;
//import classes for user input, Http requests, work with JSON data and parse JSON strings
import java.util.Scanner;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class WeatherDemoApiApplication {

    // OpenWeatherMap API key
    private static final String API_KEY = "e369ecb88ea571bdc83863de0f49f15e";

    public static void main(String[] args) throws Exception {
        // Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        // creating rest template For making HTTP requests
        RestTemplate restTemplate = new RestTemplate();
        //creating object mapper object For parsing JSON responses into java objects
        ObjectMapper mapper = new ObjectMapper();

        String[] cities = {"Houston", "Miami", "Dallas"}; // The 3 city options

        while (true) {
            System.out.println("=== Weather Dashboard ===");

            // Display the 3 cities
            for (int i = 0; i < cities.length; i++) {
                System.out.println((i + 1) + ". " + cities[i]);
            }
            System.out.println("0. Exit");
            System.out.print("Select a city: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            if (choice == 0) {
                System.out.println("Exiting...");
                break;
            }
            // Only valid choices are 1, 2, or 3
            if (choice >= 1 && choice <= cities.length) {
                String city = cities[choice - 1];
                //building the API url for the selected city
                String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city
                        + "&units=metric&appid=" + API_KEY;

                try {
                    //sending a GET request to the API and storing the response as string
                    String response = restTemplate.getForObject(url, String.class);
                    //parsing the JSON response into a JsonNode object
                    JsonNode root = mapper.readTree(response);
                    //extracting temperature,description, humidity from the "main" object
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
