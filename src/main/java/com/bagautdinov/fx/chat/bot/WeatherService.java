
package com.bagautdinov.fx.chat.bot;

import org.json.JSONArray;
import org.json.JSONObject;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class WeatherService {

    private static final String API_KEY = "bd5e378503939ddaee76f12ad7a97608";

    public String getWeather(String city) throws Exception {
        if (API_KEY.equals("myKey")) {
            return "Не задан API_KEY для OpenWeatherMap.";
        }

        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
        String url = "https://api.openweathermap.org/data/2.5/weather?q=" +
                encodedCity + "&units=metric&lang=ru&appid=" + API_KEY;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            return "Ошибка погоды.";
        }

        JSONObject json = new JSONObject(response.body());
        JSONObject main = json.getJSONObject("main");
        double temp = main.getDouble("temp");
        double feels = main.getDouble("feels_like");

        JSONArray arr = json.getJSONArray("weather");
        String descr = arr.getJSONObject(0).getString("description");

        return String.format("Погода в %s: %.1f°C, ощущается как %.1f°C, %s",
                city, temp, feels, descr);
    }
}
