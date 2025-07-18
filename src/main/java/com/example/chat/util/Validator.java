package com.example.chat.util;

public class Validator {


    public static boolean isValidEmailAddress(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email.matches(regex);
    }

    public static boolean isValidPassword(String pw){
        return (pw.length() >=8 ) && hasOneLowercase(pw) && hasOneUppercase(pw) && hasOneSpecial(pw);
    }

//    public static boolean isValidUsername(String username){
//        return username!=null;
//    }


    // helper methods
    private static boolean hasOneLowercase(String pw){

        for(int i=0;i<pw.length();i++){
            char c = pw.charAt(i);
            if(Character.isLowerCase(c)){
                return true;
            }
        }
        return false;

    }

    private static boolean hasOneUppercase(String pw){

        for(int i=0;i<pw.length();i++){
            char c = pw.charAt(i);
            if(Character.isUpperCase(c)){
                return true;
            }
        }
        return false;

    }

    private static boolean hasOneSpecial(String pw){

        String specialChars = "!@#$%^&*()-_=+[]{}|;:',.<>?/~`";

        for(int i =0;i<pw.length();i++){
            if(specialChars.contains(String.valueOf(pw.charAt(i)))){
                return true;
            }
        }
        return false;
    }




}
