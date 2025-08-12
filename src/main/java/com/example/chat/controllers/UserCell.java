package com.example.chat.controllers;

import com.example.chat.db.UserDAO;
import com.example.chat.models.User;
import com.example.chat.util.Session;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class UserCell extends ListCell<User> {

    private HBox content;
    private Label username;
    private Region region;
    private Button addButton;
    private MainChatController controller;

    public UserCell(MainChatController controller){
        super();

        this.controller = controller;

        username = new Label();
        region = new Region();
        addButton = new Button();

        HBox.setHgrow(region, Priority.ALWAYS);
        content = new HBox(username, region, addButton);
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


            if(UserDAO.isContact(user)==false){
                addButton.setText("Add");
            }
            else{
                addButton.setText("Unadd");

            }

            //add contact
            addButton.setOnAction(e -> {

                if(UserDAO.isContact(user)==false){
                    UserDAO.addContact(user);

                    // i need to add logic here

                    controller.refreshContacts();


                }
                else{
                    UserDAO.removeContact(user);
                    controller.refreshContacts();
                }

                user.toggleAdd();

                if(UserDAO.isContact(user)==false){
                    addButton.setText("Add");
                }
                else{
                    addButton.setText("Unadd");
                }


            });

            setGraphic(content);

        }
    }



}
