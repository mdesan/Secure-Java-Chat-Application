package com.example.chat.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    public static String hashPassword(String plainTextPw){
        return BCrypt.hashpw(plainTextPw, BCrypt.gensalt());
    }

    public static boolean verifyPassword(String plainTextPw , String hashedPassword) {
        return BCrypt.checkpw(plainTextPw, hashedPassword);
    }

}
