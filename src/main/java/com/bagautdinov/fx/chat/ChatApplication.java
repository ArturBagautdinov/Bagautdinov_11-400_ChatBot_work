
package com.bagautdinov.fx.chat;

import com.bagautdinov.fx.chat.view.ChatView;
import com.bagautdinov.fx.chat.view.MainView;
import com.bagautdinov.fx.chat.bot.BotService;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class ChatApplication extends Application {

    private BorderPane root;
    private Scene scene;

    private MainView mainView;
    private ChatView chatView;
    private BotService botService;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Chat Bot");

        root = new BorderPane();
        scene = new Scene(root, 500, 500);
        stage.setScene(scene);

        botService = new BotService(this);
        mainView = new MainView(this);
        chatView = new ChatView(this, botService);

        showMainView();

        stage.setOnCloseRequest(e -> System.exit(0));
        stage.show();
    }

    public void showMainView() {
        root.setCenter(mainView.getView());
    }

    public void showChatView() {
        root.setCenter(chatView.getView());
    }

    public void appendMessage(String text) {
        chatView.append(text);
    }
}
