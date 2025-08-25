package com.example.chat.util;

import com.example.chat.models.User;

public class Session {

    private  static User currentUser;
    private static User currentChatPartner;

    public static void setCurrentUser(User user){
        currentUser = user;
    }

    public static User getCurrentUser(){
        return currentUser;
    }

    public static void clear(){
        currentUser = null;
        currentChatPartner=null;
    }





    public static void setCurrentChatPartner(User user){
        user = currentChatPartner;
    }

    public static User getCurrentChatPartner(){
        return currentChatPartner;
    }






}
