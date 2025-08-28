package com.example.chat.controllers;

import com.example.chat.db.UserDAO;
import com.example.chat.models.Message;
import com.example.chat.models.User;
import com.example.chat.util.PasswordUtil;
import com.example.chat.util.Session;
import javafx.scene.control.ListCell;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Objects;

public class MessageCell extends ListCell<Message> {


        @Override
        protected void updateItem(Message message, boolean empty) {
            super.updateItem(message, empty);




            if (empty || message == null) {
                setText(null);
            }
            else {

                SimpleDateFormat sdf = new SimpleDateFormat("HH:mm MM/dd/yy");
                Timestamp timestamp = message.getTimestamp();

                String fts = sdf.format(timestamp);


                User user = UserDAO.getUserByID(message.getSender_id());

                String username = user.getUsername();

                if(username==null){
                    setText("[Deleted user]: " + message.getText());
                }

                else if(username.equals(Session.getCurrentUser().getUsername())){
                    setText("You" + ": " + message.getText());
                }

                else if(username.equals(Session.getCurrentChatPartner().getUsername())){
                    setText(username + ": " + message.getText());
                }

            }
        }


        public static void main(String [] args ){

        }

    }



