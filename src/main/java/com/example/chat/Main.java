package com.example.chat;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.sql.Timestamp;

import java.io.IOException;


public class Main extends Application {


    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/login-view.fxml"));
        Scene scene = new Scene(loader.load(), 700, 800);

        stage.setTitle("Chat");
        stage.setScene(scene);
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args){

        launch(args);
    }


}