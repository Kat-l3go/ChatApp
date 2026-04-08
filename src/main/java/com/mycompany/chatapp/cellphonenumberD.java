/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;

import java.util.regex.Pattern;

/**
 *
 * @author lab_services_student
 */
public class cellphonenumberD {
    
    public boolean checkCellPhoneNumber(String number){
        
            String regex = "^\\+27\\d{1,9}$";
        return Pattern.matches(regex, number);
    }
}
