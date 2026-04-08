/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapp;

/**
 *
 * @author lab_services_student
 */
import java.util.*;
import java.util.regex.Pattern;
public class ChatApp {
    
    private String username;
    private String password;
    private String cellPhoneNumber;

    public static void main(String[] args) {
        
        Scanner nameInput = new Scanner(System.in);

        personalD user = new personalD();

        System.out.println("Please enter your name:");
            String name = nameInput.nextLine();

        System.out.println("Please enter your surname:");
            String surname = nameInput.nextLine();

        user.setUserDetails(name, surname);

        user.displayfullname();

        Scanner loginD = new Scanner(System.in);
        
        usernameD loginDetails = new usernameD();
        
        String username;
        
        System.out.println("Please enter username: ");
        username = loginD.nextLine();
        
        if(loginDetails.checkUserName(username) ==false){
            
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
            System.out.println("Please enter username: ");
            username = loginD.nextLine();
        }
        else{
            System.out.println("Username successfully captured.");
        }
        Scanner passwordDs = new Scanner(System.in);
        
        passwordD loginPassword = new passwordD();//Creating a scanner for the password
        
        String password;
        
        System.out.println("Please enter password");
        password = passwordDs.nextLine();
        
        if(loginPassword.checkPasswordComplexity(password) ==false){
            
            System.out.println("Password is not correctly formatted, please ensure the password contains at least eight characters, capital letter, a number and a special character.");
            System.out.println("Please enter password: ");
            password = passwordDs.nextLine();
            
        }
        else{
            System.out.println("Password successfully capptured");
        }
        
        Scanner cellphonenumberD = new Scanner(System.in);
        
        cellphonenumberD userNumber= new cellphonenumberD();
        
        String number;
        
        System.out.println("Please enter cellphone number: (+27....) ");
        number = cellphonenumberD.nextLine();
        
        if(userNumber.checkCellPhoneNumber(number) == false){
            
            System.out.println("Cell phone number incorrectly formatted or does not contain intertional code");
            System.out.println("Please enter cellphone number: ");
            number = cellphonenumberD.nextLine();
            
        }
        else{
            System.out.println("Cell phone number successfuly added");
        } 
        
        loginUser login = new loginUser();
        login.loginUser(username, password, number);
    }
}
