package com.example.chat.controllers;

import com.example.chat.db.UserDAO;
import com.example.chat.models.User;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

public class ChatCell extends ListCell<User> {

    private HBox content;

    private Label username;
    private Label timestamp;
    private Label preview;
    private Button deleteChat;
    private MainChatController controller;

    public ChatCell(MainChatController controller) {

        super();

        this.controller = controller;

        username = new Label();
        preview = new Label();
        timestamp = new Label();
        deleteChat = new Button("X");

        content = new HBox(username, timestamp, preview);
        content.setSpacing(10);

    }


    @Override
    protected void updateItem(User user, boolean empty) {
        super.updateItem(user, empty);

        if (empty || user == null) {
            setText(null);
            setGraphic(null);
        } else {




        }


    }

}



