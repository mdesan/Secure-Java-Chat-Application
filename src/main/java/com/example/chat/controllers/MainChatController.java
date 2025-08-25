package com.example.chat.controllers;

import com.example.chat.client.Client;
import com.example.chat.db.MessageDAO;
import com.example.chat.db.UserDAO;
import com.example.chat.models.Message;
import com.example.chat.models.User;
import com.example.chat.util.PasswordUtil;
import com.example.chat.util.Session;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.Socket;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;


public class MainChatController implements Initializable {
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


    public ListView<User> searchResultsList;
    public TextField searchFriendsBar;
    public Button searchFriendsBtn;
    public ListView convosListView;
    public TextField searchConvosBar;
    public Button searchConvosBtn;

    //main chat
    public Label header;
    public ListView<Message> messageListView;
    public Button sendButton;
    public TextField messageInput;

    public Client client;


    private  ObservableList<User> contactList = FXCollections.observableArrayList();
    public  ListView<User> contactsListView;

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
        searchFriendsBar.clear();
        searchResultsList.getItems().clear();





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


    public void handleSearchFriends(ActionEvent actionEvent) throws SQLException {

        List<User> list = UserDAO.searchForUser(searchFriendsBar.getText());

        ObservableList<User> observableUsers = FXCollections.observableArrayList(list);
        searchResultsList.setItems(observableUsers);

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        searchResultsList.setCellFactory(listView -> new UserCell(this));
        contactsListView.setCellFactory(listView -> new ContactCell(this));
        messageListView.setCellFactory(list -> new MessageCell());

        try{
            Socket socket = new Socket("localhost", 12345);

            client = new Client(socket, Session.getCurrentUser().getUsername(), this);

            new Thread(client).start();
        }
        catch(IOException e){
            e.printStackTrace();
        }

    }


    public  void refreshContacts() {
        List<User> contacts = UserDAO.getContacts(Session.getCurrentUser());
        contactsListView.getItems().setAll(contacts);
    }


    public void loadConversation(User selectedUser){

        int currentUserID = Session.getCurrentUser().getId();
        int selectedUserId = selectedUser.getId();

        List<Message> conversation = MessageDAO.getCoversation(currentUserID, selectedUserId);

        messageListView.getItems().setAll(conversation);

        Session.setCurrentChatPartner(selectedUser);

    }


    public void sendMessage(ActionEvent actionEvent) {

        String message = messageInput.getText().trim();

        if(!message.isEmpty() && Session.getCurrentChatPartner()!=null){
            client.sendMessage(message);
            messageInput.clear();
        }

    }

    public void handleIncomingMessage(String senderUsername, String messageText) {

        User currentChatPartner = Session.getCurrentChatPartner();

        if (currentChatPartner != null) {
            // Check if the message is from the current chat partner OR from yourself
            String currentUserUsername = Session.getCurrentUser().getUsername();

            if (senderUsername.equals(currentChatPartner.getUsername()) ||
                    senderUsername.equals(currentUserUsername)) {

                // Refresh the conversation to show the new message
                loadConversation(currentChatPartner);
            }
        }

    }
}
