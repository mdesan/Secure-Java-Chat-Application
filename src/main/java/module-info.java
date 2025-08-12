module com.example.chat {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;
    requires java.desktop;


    opens com.example.chat to javafx.fxml;
    exports com.example.chat;
    exports com.example.chat.controllers;
    opens com.example.chat.controllers to javafx.fxml;
}