package com.example.chat.models;

import java.sql.Timestamp;

public class Message {

    private int id;
    private int sender_id;
    private int receiver_id;
    private String text;
    private Timestamp timestamp;

    public Message(int id, int sender_id, int receiver_id, String text, Timestamp timestamp){
        this.id = id;
        this.sender_id=sender_id;
        this.receiver_id=receiver_id;
        this.text=text;
        this.timestamp=timestamp;
    }

    //getters

    public int getId() {
        return id;
    }

    public int getSender_id() {
        return sender_id;
    }

    public int getReceiver_id() {
        return receiver_id;
    }

    public String getText(){
        return this.text;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    //setters


    public void setId(int id) {
        this.id = id;
    }

    public void setSender_id(int sender_id) {
        this.sender_id = sender_id;
    }

    public void setReceiver_id(int receiver_id) {
        this.receiver_id = receiver_id;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }




}
