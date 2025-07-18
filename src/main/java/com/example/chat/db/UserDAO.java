package com.example.chat.db;

import com.example.chat.models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class UserDAO {

    //if false -> register user
    public static boolean isUsernameTaken(String username)  {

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

    public static boolean isEmailTaken(String email){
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
    public static boolean registerUser(User user)  {
        String query  = "insert into  users (username, email, hashed_password) values (?, ?, ?)";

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

    //
    public static boolean deleteAccount(User user){
        String query = "delete from users where id = ?";


        try(Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(query) ){

            statement.setString(1, String.valueOf(user.getId()));
            int rowsAffected = statement.executeUpdate();
            return rowsAffected >0;

        }
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    public static User getUserFromDatabase(String usrOrEmail){
        String query = "select * from users where username = ? or email = ?";

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(query)){

            statement.setString(1, usrOrEmail);
            statement.setString(2, usrOrEmail);

            ResultSet resultSet = statement.executeQuery();

            if(resultSet.next()){
                return new User(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getString("email"),
                        resultSet.getString("hashed_Password"), resultSet.getTimestamp("created_At"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;

    }






}
