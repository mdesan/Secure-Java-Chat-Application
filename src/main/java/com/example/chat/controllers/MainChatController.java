package com.example.chat.controllers;

import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class MainChatController {
    public StackPane leftPanelContent;
    public VBox convoContent;
    public VBox contactsContent;
    public VBox addFriendContent;

    public void showConvoContent(){
        convoContent.setVisible(true);
        contactsContent.setVisible(false);
        addFriendContent.setVisible(false);
    }
    public void showContactsContent(){
        convoContent.setVisible(false);
        contactsContent.setVisible(true);
        addFriendContent.setVisible(false);
    }

    public void showAddFriendContent(){
        convoContent.setVisible(false);
        contactsContent.setVisible(false);
        addFriendContent.setVisible(true);
    }

}
