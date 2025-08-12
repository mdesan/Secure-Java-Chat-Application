package com.example.chat.db;

import com.example.chat.models.User;
import com.example.chat.util.Session;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class UserDAO {

    //if false -> register user
    public static boolean isUsernameTaken(String username) {

        String query = "select count(*) from users where username = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, username);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;

    }

    public static boolean isEmailTaken(String email) {
        String query = "select count(*) from users where email = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    //add user to database
    public static boolean registerUser(User user) {
        String query = "insert into  users (username, email, hashed_password) values (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, user.getUsername());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getHashedPassword());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    //
    public static boolean deleteAccount(User user) {
        String query = "delete from users where id = ?";


        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, String.valueOf(user.getId()));
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    public static User getUserFromDatabase(String usrOrEmail) {
        String query = "select * from users where username = ? or email = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, usrOrEmail);
            statement.setString(2, usrOrEmail);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return new User(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getString("email"),
                        resultSet.getString("hashed_password"), resultSet.getTimestamp("created_at"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;

    }

    public static List<User> searchForUser(String input) throws SQLException {

        List<User> result = new ArrayList<>();
        String query = "select * from users where username like ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, "%" + input + "%");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                String username = rs.getString("username");
                int id = rs.getInt("id");
                String email = rs.getString("email");
                String hashed_password = rs.getString("hashed_password");
                Timestamp created_at = rs.getTimestamp("created_at");


                User user = new User(id, username, email, hashed_password, created_at);


                if (user.getId() != Session.getCurrentUser().getId()) {
                    result.add(user);
                }


            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }


    //contact stuff --------------------------------------------------------------------

    public static boolean addContact(User contactToAdd) {

        String query = "insert into  contacts (user_id, contact_id) values (?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, Session.getCurrentUser().getId());
            statement.setInt(2, contactToAdd.getId());


            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    public static boolean removeContact(User contactToRemove) {
        String query = "delete from contacts where user_id = ? and contact_id = ?";


        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, Session.getCurrentUser().getId());
            statement.setInt(2, contactToRemove.getId());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    public static boolean isContact(User user) {

        String query = "select count(*) from contacts where user_id = ? and contact_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, Session.getCurrentUser().getId());
            statement.setInt(2, user.getId());
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static User getUserByID(int id) {
        String query = "select * from users where id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, id);


            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return new User(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getString("email"),
                        resultSet.getString("hashed_password"), resultSet.getTimestamp("created_at"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;

    }



    public static List<User> getContacts(User user) {

        List<User> contacts = new ArrayList<>();

        String query = "select * from contacts where user_id = ?";


        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, user.getId());
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {

                int contactID = rs.getInt("contact_id");

                User contact = UserDAO.getUserByID(contactID);

                contacts.add(contact);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }


        return contacts;
    }
}
