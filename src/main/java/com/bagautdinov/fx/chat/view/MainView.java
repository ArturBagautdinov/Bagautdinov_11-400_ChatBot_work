
package com.bagautdinov.fx.chat.view;

import com.bagautdinov.fx.chat.ChatApplication;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MainView {

    private ChatApplication app;
    private VBox root;

    public MainView(ChatApplication app) {
        this.app = app;
        createView();
    }

    private void createView() {
        root = new VBox(20);
        root.setAlignment(Pos.CENTER);

        Label title = new Label("Добро пожаловать в чат-бот на JavaFX");
        Button startBtn = new Button("Начать чат");

        startBtn.setOnAction(e -> app.showChatView());

        root.getChildren().addAll(title, startBtn);
    }

    public VBox getView() {
        return root;
    }
}
