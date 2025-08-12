package com.example.chat.models;

import java.sql.Timestamp;

public class User {

    private int id;
    private String username;
    private String email;
    private String hashedPassword;
    private Timestamp createdAt;
    private boolean added = false;

    //for loading from database
    public User(int id, String username, String email, String hashedPassword, Timestamp createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.hashedPassword = hashedPassword;
        this.createdAt = createdAt;
    }

    //for registering to database
    public User(String username, String email, String hashedPassword){
        this.username=username;
        this.email=email;
        this.hashedPassword=hashedPassword;
    }


    //getters
    public int getId() {
        return id;
    }

    public String getUsername(){
        return this.username;
    }

    public String getEmail() {
        return email;
    }

    public String getHashedPassword(){
        return this.hashedPassword;
    }

    public Timestamp getCreatedAt(){
        return this.createdAt;
    }

    public boolean getAdded(){
        return this.added;
    }


    //setters
    public void setId(int id){
        this.id=id;
    }

    public void setUsername(String username){
        this.username=username;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public void setHashedPassword(String hashedPassword){
        this.hashedPassword=hashedPassword;
    }

    public void setCreatedAt(Timestamp createdAt){
        this.createdAt=createdAt;
    }

    public void toggleAdd(){
        this.added = !this.added;
    }



}
