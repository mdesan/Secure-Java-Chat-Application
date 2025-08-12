package com.example.chat.controllers;

import com.example.chat.db.UserDAO;
import com.example.chat.models.User;
import com.example.chat.util.PasswordUtil;
import com.example.chat.util.Session;
import com.example.chat.util.Validator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class SignUpController {
    public TextField usernameTextField;
    public TextField emailTextField;
    public TextField passwordTextField;


    @FXML public Label enterAllFieldsLabel;
    @FXML public Label usernameTakenLabel;
    @FXML public Label invalidPasswordLabel;
    @FXML public Label invalidEmailLabel;
    @FXML public Label emailTakenLabel;

    private final ArrayList<Label> warningLabels = new ArrayList<>();



    @FXML
    public void initialize() {
        warningLabels.addAll(Arrays.asList(
                enterAllFieldsLabel,
                usernameTakenLabel,
                invalidEmailLabel,
                invalidPasswordLabel,
                emailTakenLabel
        ));
    }

    public void goToLoginPage(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/login-view.fxml"));
        Scene scene = new Scene(loader.load(), 700, 800);
        Stage stage = (Stage) usernameTextField.getScene().getWindow();

        stage.setScene(scene);
    }

    public void handleSignup(ActionEvent actionEvent) throws IOException{



        clearWarningLabels();

        String username = usernameTextField.getText();
        String email = emailTextField.getText();
        String password = passwordTextField.getText();


        if(username.isEmpty() || email.isEmpty() || password.isEmpty()){
            enterAllFieldsLabel.setVisible(true);
            enterAllFieldsLabel.setManaged(true);
        }
        else if(!Validator.isValidEmailAddress(email)) {
            invalidEmailLabel.setVisible(true);
            invalidEmailLabel.setManaged(true);
        }
        else if(!Validator.isValidPassword(password)) {
            invalidPasswordLabel.setVisible(true);
            invalidPasswordLabel.setManaged(true);
        }
        else if(UserDAO.isEmailTaken(email)) {
            emailTakenLabel.setVisible(true);
            emailTakenLabel.setManaged(true);
        }
        else if(UserDAO.isUsernameTaken(username)){
            usernameTakenLabel.setVisible(true);
            usernameTakenLabel.setManaged(true);
        }

        //
        else{
            String hp = PasswordUtil.hashPassword(password);
            User user = new User(username, email, hp );
            UserDAO.registerUser(user);



            user = UserDAO.getUserFromDatabase(user.getUsername());

            Session.clear();
            Session.setCurrentUser(user);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/mainchat-view.fxml"));
            Scene scene = new Scene(loader.load(), 850, 750);

// 💡 Always get the controller *after* loading the FXML
            MainChatController controller = loader.getController();

// 🟢 Now it's safe to call methods on the controller
            controller.refreshContacts();

            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);


        }

        }




    public void clearWarningLabels(){

        for(Label label : warningLabels){
            label.setVisible(false);
        }
    }

}
