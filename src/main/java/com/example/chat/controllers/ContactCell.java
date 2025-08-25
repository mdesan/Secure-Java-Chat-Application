package com.example.chat.controllers;

import com.example.chat.db.UserDAO;
import com.example.chat.models.User;
import com.example.chat.util.Session;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;



public class ContactCell extends ListCell<User> {


    private HBox content;
    private Label username;
    private Region region;
    private Button unaddBtn;
    private Button goToChatBtn;
    private MainChatController controller;

    public ContactCell(MainChatController controller){
        super();

        this.controller = controller;

        username = new Label();
        region = new Region();
        unaddBtn = new Button();
        unaddBtn.setText("Unadd");
        goToChatBtn = new Button();

        goToChatBtn.setText("Chat");


        HBox.setHgrow(region, Priority.ALWAYS);
        content = new HBox(username, region, unaddBtn, goToChatBtn);
        content.setSpacing(10);


    }

    @Override
    protected void updateItem(User user, boolean empty) {
        super.updateItem(user, empty);

        if (empty || user == null) {
            setText(null);
            setGraphic(null);
        } else {
            username.setText(user.getUsername());


            unaddBtn.setOnAction(e -> {

                UserDAO.removeContact(user);
                controller.refreshContacts();


            });

            goToChatBtn.setOnAction(e -> {

                controller.header.setText(user.getUsername());
                controller.loadConversation(user);
                Session.setCurrentChatPartner(user);

            });

            setGraphic(content);



        }
    }




}
