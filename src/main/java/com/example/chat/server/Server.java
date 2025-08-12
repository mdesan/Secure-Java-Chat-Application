package com.example.chat.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Server {

    private static final int port = 12345;
    private static List<ClientHandler> clients = new ArrayList<>();

    public static void main (String[] args) throws IOException {
        System.out.println("Server is running...");


        try(ServerSocket serverSocket = new ServerSocket(port)){

            while(true){
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket);

                ClientHandler clientHandler = new ClientHandler(clientSocket, clients);
                clients.add(clientHandler);

                Thread thread = new Thread(clientHandler);
                thread.start();

            }

        }
        catch(IOException e){
            System.err.println("Server error: " + e.getMessage());

        }

    }

}
