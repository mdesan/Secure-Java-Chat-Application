package com.example.chat.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

    private static final String url =System.getenv("dbURL");
    private static final String user=System.getenv("dbUser");
    private static final String pw = System.getenv("dbPassword");



    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url,user,pw);
    }

//    public static void main(String[] args) {
//        try (Connection conn = DBConnection.getConnection()) {
//            if (conn != null) {
//                System.out.println("Database connection successful!");
//            } else {
//                System.out.println("Failed to connect to the database.");
//            }
//        } catch (SQLException e) {
//            System.out.println("❌ Database connection failed:");
//            e.printStackTrace();
//        }
//    }

}
