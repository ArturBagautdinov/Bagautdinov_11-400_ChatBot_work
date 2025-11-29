
package com.bagautdinov.fx.chat.bot;

import com.bagautdinov.fx.chat.ChatApplication;

public class BotService {

    private ChatApplication app;
    private WeatherService weatherService;
    private ExchangeService exchangeService;

    public BotService(ChatApplication app) {
        this.app = app;
        this.weatherService = new WeatherService();
        this.exchangeService = new ExchangeService();
    }

    public String handleUserInput(String input) {
        if (input == null || input.isBlank()) {
            return "Пустая команда. Напиши 'list', чтобы увидеть команды.";
        }

        String[] parts = input.trim().split("\\s+");
        String cmd = parts[0].toLowerCase();

        switch (cmd) {
            case "list":
                return getHelpText();

            case "weather":
                if (parts.length < 2) {
                    return "Использование: weather <город>";
                }
                String city = input.substring("weather".length()).trim();
                try {
                    return weatherService.getWeather(city);
                } catch (Exception e) {
                    return "Не удалось получить погоду.";
                }

            case "exchange":
            case "rate":
                if (parts.length < 2) {
                    return "Использование: exchange <КОД_ВАЛЮТЫ>";
                }
                String code = parts[1].toUpperCase();
                try {
                    return exchangeService.getRateToRub(code);
                } catch (Exception e) {
                    return "Не удалось получить курс валют.";
                }

            case "quit":
                app.showMainView();
                return "Вы вышли на главную страницу.";

            default:
                return "Неизвестная команда. Напиши 'list'.";
        }
    }

    private String getHelpText() {
        return "Доступные команды:\n" +
                "list - показать команды\n" +
                "weather \"Город\" - погода в городе\n" +
                "exchange \"КОД\" - курс валюты\n" +
                "quit - выход на главную страницу";
    }
}
