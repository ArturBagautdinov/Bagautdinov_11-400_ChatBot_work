
package com.bagautdinov.fx.chat.view;

import com.bagautdinov.fx.chat.ChatApplication;
import com.bagautdinov.fx.chat.bot.BotService;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

public class ChatView {

    private ChatApplication app;
    private BotService botService;

    private BorderPane root;
    private TextArea chatArea;
    private TextField inputField;
    private Button sendButton;

    public ChatView(ChatApplication app, BotService botService) {
        this.app = app;
        this.botService = botService;
        createView();
    }

    private void createView() {
        root = new BorderPane();

        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);

        ScrollPane scrollPane = new ScrollPane(chatArea);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        inputField = new TextField();
        inputField.setPromptText("Введите команду...");

        sendButton = new Button("Отправить");
        sendButton.setOnAction(e -> sendMessage());

        inputField.setOnAction(e -> sendMessage());

        HBox bottom = new HBox(10, inputField, sendButton);
        bottom.setPadding(new Insets(10));

        root.setCenter(scrollPane);
        root.setBottom(bottom);

        append("Бот: Привет! Напиши 'list', чтобы увидеть все доступные команды.");
    }

    private void sendMessage() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) return;

        append("Вы: " + text);
        inputField.clear();

        String response = botService.handleUserInput(text);
        if (response != null && !response.isEmpty()) {
            append("Бот: " + response);
        }
    }

    public BorderPane getView() {
        return root;
    }

    public void append(String text) {
        chatArea.appendText(text + "\n");
    }
}
