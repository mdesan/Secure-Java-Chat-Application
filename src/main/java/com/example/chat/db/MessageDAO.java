package com.example.chat.db;

import com.example.chat.models.Message;
import com.example.chat.models.User;
import com.example.chat.util.Session;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public static List<Message> getCoversation(int user1, int user2){

        List<Message> conversation = new ArrayList<>();

        String query = "select * from messages where (sender_id = ? and receiver_id = ?) or (sender_id = ? and receiver_id = ?) order by timestamp";


        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, user1);
            statement.setInt(2, user2);
            statement.setInt(3, user2);
            statement.setInt(4, user1);

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {

                 int id = rs.getInt("id");
                 int sender_id = rs.getInt("sender_id");
                 int receiver_id = rs.getInt("receiver_id");
                 String text = rs.getString("message_text");
                Timestamp timestamp = rs.getTimestamp("timestamp");

                Message message = new Message(id, sender_id, receiver_id, text, timestamp);

                conversation.add(message);


            }

        } catch (SQLException e) {
            e.printStackTrace();
        }


        return conversation;

    }


    //add message into database
    public static boolean sendMessage(User user,User recipient, String text) {

        String query = "insert into  messages (sender_id, receiver_id, message_text) values (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, recipient.getId());
            statement.setInt(2, user.getId());
            statement.setString(3, text);


            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }




}
