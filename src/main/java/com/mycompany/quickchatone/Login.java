/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatone;

import java.util.Scanner;

//login class
public class Login {
    
    Scanner user = new Scanner(System.in);
//decared variables to store the information from the user
    String userNameStore;
    String passwordStore;
    String cellNumStore;
//method to check if the username fits the requirements
    boolean checkUserName(String username) {
        if (username.contains("_") && username.length() <= 5) {
            
            return true;
        } else {
            return false;
        }

    }
//method to check if the password fits the complexity requirements
    boolean checkPasswordComplexity(String password) {
        if (password.matches(".*[A-z].*") && password.matches(".*\\d.*") && password.matches(".*[^a-zA0-9].*") && password.length() >= 8) {
            return true;
        } else {
            
        }
        return false;
    }
//method to check if the cell phone number has an international code
    boolean checkCellPhoneNumber(String cellNum) {
        if (cellNum.matches("^\\+27[6-9][0-9]{8}$")) {
            
            return true;
        } else {
            System.out.println("Invalid cellphone number or does not contain international code");
        }
        return false;

    }
//method to register the user
    String registerUser() {
        System.out.println("=========Register=========");
        System.out.println("Enter your username");
        String username = user.nextLine();
        if (checkUserName(username)) {
            System.out.println("Username successfuly captured");
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than 5 charecters in length ");
 }
       
        System.out.println("Enter your Password");
        String password = user.nextLine();
        if (checkPasswordComplexity(password)){
            System.out.println("Password captured successfully");
        }else {
            System.out.println("Password incorrectly formatted; please ensure your password contains atleast 8 charecters, a capital letter,a number and a special charecter");
        }
        
    
        System.out.println("Enter your SA Cellphone number");
        String cellNum = user.nextLine();
        if (checkCellPhoneNumber(cellNum)){
             System.out.println("Cellphone number successfully added");
        }else{
            System.out.println("Invalid cellphone number or does not contain international code");
        }
//Assigning the decared variables with secondary variables so that what ever is in the first variables itll refect on the other variables
        if (checkUserName(username) && checkPasswordComplexity(password) && checkCellPhoneNumber(cellNum)) {
            userNameStore = username;
            passwordStore = password;
            cellNumStore = cellNum;
            System.out.println("Registration successful");
        } else {
            System.out.println("Registration failed. Try again");

        }
          return null;
    }
//method to log in the user
    boolean loginUser() {
        //check if user has inputed a user name for the login to continue
        if (userNameStore == null) {
            System.out.println("User not registred");
            return true;
        }
        System.out.println("=============Login==========");
        System.out.println("Enter your first name");
        String firstName = user.nextLine();
        System.out.println("Enter your last name");
        String lastName = user.nextLine();
        System.out.println("Enter your username");
        String username = user.nextLine();
        System.out.println("Enter your password");
        String password = user.nextLine();
        System.out.println("Enter your SA Cellphone number");
        String cellNum = user.nextLine();

        if (username.equals(userNameStore) && password.equals(passwordStore) && cellNum.equals(cellNumStore)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login unsuccessful");
        }
        return false;

    } 
    
    
}
