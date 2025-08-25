package com.example.chat.server;

import com.example.chat.client.Client;
import com.example.chat.db.MessageDAO;
import com.example.chat.db.UserDAO;
import com.example.chat.models.User;
import com.example.chat.util.Session;

import java.io.*;
import java.net.Socket;
import java.util.List;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader input;
    private BufferedWriter output;
    private String username;
    private static List<ClientHandler> clients;

    public ClientHandler(Socket socket, List<ClientHandler> clients){
        try{
            this.socket=socket;
            ClientHandler.clients = clients;
            this.input=  new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.output= new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        } catch(IOException e){
            closeEverything();
        }
    }



    private ClientHandler findClientByUsername(String username){
        for(ClientHandler client : clients){
            if(client.username!=null && client.username.equals(username)){
                return client;
            }
        }
        return null;
    }

    private void sendToClient(String message){
        try{
            output.write(message);
            output.newLine();
            output.flush();
        }
        catch(IOException e){
            closeEverything();

        }
    }



    @Override
    public void run() {
        try{
            this.username= input.readLine();
            System.out.println(username + " has connected.");

            String message;
            while((message = input.readLine()) != null){

                if(message.startsWith("MESSAGE:")){
                    String [] parts = message.split(":", 3);
                    if(parts.length==3){
                        String recipientUserName = parts[1];
                        String messageText = parts[2];

                        User sender = UserDAO.getUserFromDatabase(this.username);
                        User recipient = UserDAO.getUserFromDatabase(recipientUserName);

                        if(sender != null && recipient !=null){
                            MessageDAO.sendMessage(sender, recipient, messageText);

                            ClientHandler recipientClient = findClientByUsername(recipientUserName);
                            if(recipientClient != null){
                                recipientClient.sendToClient(this.username + ":" + messageText);
                            }

                            this.sendToClient(this.username + ":" + recipientUserName + ": " + messageText);
                        }

                    }
                }
            }
        }
        catch (IOException e) {
            System.out.println("Connection with " + username + " lost.");
        }
        finally {
            clients.remove(this);
            closeEverything();
        }

    }

    private void closeEverything(){
        try{
            if(input!=null) input.close();
            if(output!=null) output.close();
            if(socket!=null) socket.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
