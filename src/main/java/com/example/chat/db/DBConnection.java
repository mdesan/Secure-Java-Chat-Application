package com.example.chat.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

    private static final String url ="jdbc:mysql://localhost:3306/chat_app_db";
    private static final String user="root";
    private static final String pw = "Newlaptop911@";

//    private static final String url ="jdbc:mysql://192.168.1.184:3306/chat_app_db";
//    private static final String user="thinkpad";
//    private static final String pw = "Newlaptop911@";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url,user,pw);
    }

//    public static void main(String[] args) {
//        try (Connection conn = DBConnection.getConnection()) {
//            if (conn != null) {
//                System.out.println("✅ Database connection successful!");
//            } else {
//                System.out.println("❌ Failed to connect to the database.");
//            }
//        } catch (SQLException e) {
//            System.out.println("❌ Database connection failed:");
//            e.printStackTrace();
//        }
//    }

}
