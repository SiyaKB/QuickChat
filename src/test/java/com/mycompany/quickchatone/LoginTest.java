/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchatone;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class LoginTest {
    
    public LoginTest() {
    }

    /**
     * Test of checkUserName method, of class Login.
     */
    @Test
    public void testCheckUserNameTrue() {
        String firstName="";
        String lastName="";
        System.out.println("Welcome"+ firstName+ lastName+ "Its great to see you");
        String username = "kyl_1";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkUserName(username);
        assertEquals(expResult, result);
    }
    @Test
    public void testCheckUserNameFalse() {
        System.out.println("User name is not formatted ; please ensure that your username contains an underscore and is no more than 5 charecters long");
        String username = "Kyle!!!!!!!";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkUserName(username);
        assertEquals(expResult, result);
        
    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @Test
    public void testCheckPasswordComplexityTrue() {
        System.out.println("Password successfully captured");
        String password = "Ch&&sec@ke99!";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
       
    }

    
    @Test
    public void testCheckPasswordComplexityFalse() {
        System.out.println("Pssword incorrectly formatted; please ensure your password contains atleast 8 charecters, a capital letter,a number and a special charecter");
        String password = "password";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
    } 
    /**
     * Test of checkCellPhoneNumber method, of class Login.
     */
    @Test
    public void testCheckCellPhoneNumberTrue() {
        System.out.println("checkCellPhoneNumber");
        String cellNum = "+27838968976";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkCellPhoneNumber(cellNum);
        assertEquals(expResult, result);
        
    }

     @Test
    public void testCheckCellPhoneNumberFalse() {
        System.out.println("Cell number is incorrectly formatted or does not contain an international code, please enter the correct number and try again");
        String cellNum = "08699553";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkCellPhoneNumber(cellNum);
        assertEquals(expResult, result);
    }
    /**
     * Test of registerUser method, of class Login.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        Login instance = new Login();
        instance.registerUser();
        
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
     public void testLoginUserTrue() {
        System.out.println("loginUser");
        Login instance = new Login();
        String username = "kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellNum = "+27838968976";
        boolean expResult= true;
        boolean result= instance.loginUser();
        assertEquals(expResult, result);        
        
        
    }
   
}
  
