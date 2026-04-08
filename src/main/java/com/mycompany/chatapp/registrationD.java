/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;

/**
 *
 * @author lab_services_student
 */
import java.util.Scanner;

public class registrationD {
    
    private String username;
    private String password;
    private String number;

    public void registerUser(){

        Scanner input = new Scanner(System.in);

        usernameD usernameCheck = new usernameD();
        passwordD passwordCheck = new passwordD();
        cellphonenumberD phoneCheck = new cellphonenumberD();
}
    public String getusername(){
        return username;
    }
    public String getpassword(){
        return password;
    }
    public String getnumber(){
        return number;
    }
}
