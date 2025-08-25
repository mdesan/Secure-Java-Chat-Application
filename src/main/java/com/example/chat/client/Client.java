package com.example.chat.client;

import com.example.chat.controllers.MainChatController;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;
import javafx.application.Platform;

public class Client extends Thread{
    private Socket socket;
    private BufferedReader reader;
    private BufferedWriter writer;
    private String username;
    private MainChatController controller;

    public Client(Socket socket, String username, MainChatController controller) {
        try {
            this.socket = socket;
            this.controller = controller;
            this.writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.username = username;

            sendMessage(username);
            listenForMessages();
        } catch (IOException e) {
            closeEverything(socket, reader, writer);
        }
    }

    public void sendMessage(String message) {
        try {
            writer.write(message);
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            closeEverything(socket, reader, writer);
        }
    }

    public void listenForMessages() {
        new Thread(() -> {
            String msgFromServer;
            while (socket.isConnected()) {
                try {
                    msgFromServer = reader.readLine();
                    if (msgFromServer != null) {

                        String[] parts = msgFromServer.split(":", 2);
                        if (parts.length == 2) {
                            String senderUsername = parts[0];
                            String messageText = parts[1];

                            // Update UI on JavaFX thread
                            Platform.runLater(() -> {
                                controller.handleIncomingMessage(senderUsername, messageText);
                            });
                        }
                    }
                } catch (IOException e) {
                    closeEverything(socket, reader, writer);
                    break;
                }
            }
        }).start();
    }

    public void closeEverything(Socket socket, BufferedReader reader, BufferedWriter writer) {
        try {
            if (reader != null) reader.close();
            if (writer != null) writer.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException {
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter your username: ");
//        String username = scanner.nextLine();
//
//        Socket socket = new Socket("localhost", 12345); // or server IP
//        Client client = new Client(socket, username);
//
//        while (true) {
//            String msg = scanner.nextLine();
//            client.sendMessage(msg);
//        }
    }


}
