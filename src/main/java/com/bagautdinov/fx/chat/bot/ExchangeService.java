
package com.bagautdinov.fx.chat.bot;

import org.json.JSONObject;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeService {

    private static final String URL = "https://www.cbr-xml-daily.ru/daily_json.js";

    public String getRateToRub(String code) throws Exception {

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            return "Ошибка курса валют.";
        }

        JSONObject json = new JSONObject(response.body());
        JSONObject valute = json.getJSONObject("Valute");

        if (!valute.has(code)) {
            return "Валюта " + code + " не найдена.";
        }

        JSONObject cur = valute.getJSONObject(code);
        double value = cur.getDouble("Value");
        int nominal = cur.getInt("Nominal");

        return String.format("1 %s = %.2f RUB", code, value / nominal);
    }
}
