package com.example.chat.controllers;

import com.example.chat.db.UserDAO;
import com.example.chat.models.User;
import com.example.chat.util.PasswordUtil;
import com.example.chat.util.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;


public class MainChatController {
    public StackPane leftPanelContent;
    public VBox convoContent;
    public VBox contactsContent;
    public VBox addFriendContent;
    public Button settingsButton;
    public VBox settingsContent;
    public Hyperlink signOutButton;
    public Label confirmSignoutLabel;
    public Hyperlink yesSignOutButton;
    public Hyperlink noSignOutButton;
    public Label accUsernameLabel;
    public Label accEmailLabel;
    public Hyperlink changeEmailButton;
    public Hyperlink changePasswordButton;
    public Hyperlink delAccButton;
    public Label confirmDelAccLabel;
    public TextField confirmAccDelTextField;
    public Button confirmDeleteAccount;
    public Button cancelDelAccBtn;
    public Label incorrectPwLbl;
    public TextField changePwBtn;
    public Label entrNewPwLbl;
    public Label entrNewPwAgainLbl;

    public void showConvoContent(){
        convoContent.setVisible(true);
        contactsContent.setVisible(false);
        addFriendContent.setVisible(false);

        settingsContent.setVisible(false);

    }
    public void showContactsContent(){
        convoContent.setVisible(false);
        contactsContent.setVisible(true);
        addFriendContent.setVisible(false);

        settingsContent.setVisible(false);

    }

    public void showAddFriendContent(){
        convoContent.setVisible(false);
        contactsContent.setVisible(false);
        addFriendContent.setVisible(true);

        settingsContent.setVisible(false);

    }

    public void showSettingsContent(ActionEvent actionEvent) {
        convoContent.setVisible(false);
        contactsContent.setVisible(false);
        addFriendContent.setVisible(false);
        settingsContent.setVisible(true);

        accEmailLabel.setText("Email: " + Session.getCurrentUser().getEmail());
        accUsernameLabel.setText("Username: " + Session.getCurrentUser().getUsername());

    }


    public void signOut(ActionEvent actionEvent) {

        signOutButton.setVisited(false);
        confirmSignoutLabel.setVisible(true);
        confirmSignoutLabel.setManaged(true);
        yesSignOutButton.setVisible(true);
        yesSignOutButton.setManaged(true);
        noSignOutButton.setVisible(true);
        noSignOutButton.setManaged(true);

    }

    public void confirmSignOut(ActionEvent actionEvent) throws IOException {

        Session.clear();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/login-view.fxml"));
        Scene scene = new Scene(loader.load(), 700, 800);
        Stage stage = (Stage) settingsButton.getScene().getWindow();

        stage.setScene(scene);
    }

    public void declineSignOut(ActionEvent actionEvent) {
        yesSignOutButton.setVisible(false);
        yesSignOutButton.setManaged(false);
        noSignOutButton.setVisible(false);
        noSignOutButton.setManaged(false);
        confirmSignoutLabel.setVisible(false);
        confirmSignoutLabel.setManaged(false);
        signOutButton.setVisited(false);
        noSignOutButton.setVisited(false);
    }

    public void deleteAccount(ActionEvent actionEvent) {
        delAccButton.setVisited(false);
        confirmAccDelTextField.setVisible(true);
        confirmDelAccLabel.setVisible(true);
        cancelDelAccBtn.setVisible(true);
        confirmDeleteAccount.setVisible(true);

    }

    //calls method from userdao
    public void confirmDelAcc(ActionEvent actionEvent) throws IOException {

        String pw = confirmAccDelTextField.getText();
        User user = Session.getCurrentUser();
        String hashedPw = user.getHashedPassword();

        if(PasswordUtil.verifyPassword(pw, hashedPw)){

            UserDAO.deleteAccount(user);

            Session.clear();


            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/login-view.fxml"));
            Scene scene = new Scene(loader.load(), 700, 800);
            Stage stage = (Stage) settingsButton.getScene().getWindow();

            stage.setScene(scene);
        }
        else{
            incorrectPwLbl.setVisible(true);
        }



    }

    public void cancelAccDel(ActionEvent actionEvent) {
        confirmAccDelTextField.setVisible(false);
        confirmDelAccLabel.setVisible(false);
        cancelDelAccBtn.setVisible(false);
        confirmDeleteAccount.setVisible(false);
        incorrectPwLbl.setVisible(false);
    }
}
