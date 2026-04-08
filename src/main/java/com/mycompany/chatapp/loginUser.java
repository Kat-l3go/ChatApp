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

public class loginUser {
   
    public boolean loginUser(String registeredusername, String registeredpassword, String registerednumber) {

        Scanner input = new Scanner(System.in);

        System.out.println("\nLOGIN DETAILS");

        System.out.println("Enter username: ");
        String username = input.nextLine();

        System.out.println("Enter password: ");
        String password = input.nextLine();
       
        System.out.println("Enter cellphone numbers: (+27...) ");
        String number = input.nextLine();

        if (username.equals(registeredusername) && password.equals(registeredpassword) && number.equals(registerednumber)){
            System.out.println("Login successful! Welcome " + username);
                return true;
        } else {
            System.out.println("Login failed! Incorrect username or password or cellphone number.");
                return false;
        }
    }
}