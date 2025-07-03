package com.example.chat.db;

import com.example.chat.models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    //if false -> register user
    public boolean isUsernameTaken(String username) throws SQLException {

        String query = "select count(*) from users where username = ?";

        try(Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(query)){
            statement.setString(1, username);
            ResultSet resultSet = statement.executeQuery();

            if(resultSet.next()){
                return resultSet.getInt(1) > 0;
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }

        return false;

    }

    public boolean isEmailTaken(String email){
        String query = "select count(*) from users where email = ?";

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(query)){
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();

            if(resultSet.next()){
                return resultSet.getInt(1) > 0;
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }

        return false;
    }

    //add user to database
    public boolean registerUser(User user) throws SQLException {
        String query  = "insert into  users (username, email, password) values (?, ?, ?)";

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(query)){
            statement.setString(1, user.getUsername());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getHashedPassword());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        }

        catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }




}
