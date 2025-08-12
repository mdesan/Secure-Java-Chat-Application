package com.example.chat.server;

import java.io.*;
import java.net.Socket;
import java.util.List;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader input;
    private BufferedWriter output;
    private String username;

    public ClientHandler(Socket socket, List<ClientHandler> clients){
        try{
            this.socket=socket;
            this.input=  new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.output= new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        } catch(IOException e){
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
                System.out.println(username + ": " + message);
            }


        }
        catch (IOException e) {
            System.out.println("Connection with " + username + " lost.");
        }
        finally {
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
