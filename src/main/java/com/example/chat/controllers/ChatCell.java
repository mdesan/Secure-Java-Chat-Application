package com.example.chat.controllers;

import com.example.chat.db.UserDAO;
import com.example.chat.models.User;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ChatCell extends ListCell<User> {

    private HBox content;

    private Label username;
    private Label timestamp;
    private Label preview;
    private Button deleteChat;
    private MainChatController controller;
    private VBox vbox;
    private HBox cell;

    public ChatCell(MainChatController controller) {

        super();

        this.controller = controller;


        username = new Label();
        preview = new Label();

        vbox = new VBox(username, preview);

        timestamp = new Label();
        deleteChat = new Button("X");

        cell = new HBox(vbox, timestamp);

        content = new HBox(cell, deleteChat);
        content.setSpacing(10);

        cell.setOnMouseClicked(event -> {
            if (!isEmpty() && getItem() != null) {
                controller.header.setText(getItem().getUsername());
                controller.loadConversation(getItem());
            }
        });

        deleteChat.setOnAction(e -> {



        });



    }


    @Override
    protected void updateItem(User user, boolean empty) {
        super.updateItem(user, empty);

        if (empty || user == null) {
            setText(null);
            setGraphic(null);
        }
        else {



        }


    }

}



