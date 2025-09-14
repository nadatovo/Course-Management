/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coursemangment;

/**
 *
 * @author nada1
 */
public abstract class User {
    private static String name;
    private static String email;
    private static String password;
    
     public User(){
         
     }

    public User(String name, String email, String password) {
        this.name = name;
        if( email.contains("@adm") || email.contains("@std") || email.contains("@ins")){
            this.email = email;
        }else{
            System.out.println("invalid email");
        }
        this.password = password;
    }

    public static String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static String getEmail() {
        return email;
    }

    public String setEmail(String email) {
        if(email.contains("@adm")||email.contains("@std")||email.contains("@ins")){
            return ("invalid email");
        }else{
            this.email = email;
        }
        return null;
    }

    public static String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    } 
    
}
