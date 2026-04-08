/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;

/**
 *
 * @author lab_services_student
 */
public class personalD {

    private String name;
    private String surname;

    public void setUserDetails(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public String getname() {
        return name;
    }

    public String getsurname() {
        return surname;
    }

    public void displayfullname() {
        System.out.println("Please enter your name and surname: " + name + " " + surname);
    }
}
