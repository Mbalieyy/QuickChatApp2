/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chatapp.services;

import java.util.regex.Pattern;
/**
 *
 * @author Student
 */
public class Login {
    
     // Stored user information
    private String storedUsername;
    private String storedPassword;
    private String storedCellNumber;
    private String firstName;
    private String lastName;
    
    // Constructor
    public Login() {
        this.storedUsername = "";
        this.storedPassword = "";
        this.storedCellNumber = "";
        this.firstName = "";
        this.lastName = "";
    }
    
    /**
     * Check if username is valid
     * Must contain underscore (_) and be 5 characters or less
     */
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }
    
    /**
     * Check if password meets complexity requirements
     * - At least 8 characters
     * - Contains a capital letter
     * - Contains a number
     * - Contains a special character
     */
    public boolean checkPasswordComplexity(String password) {
        String passwordPattern = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
        return Pattern.matches(passwordPattern, password);
    }
    
    /**
     * Check if cell phone number is valid
     * Must start with +27 and have 9 digits (total 12 characters)
     */
    public boolean checkCellPhoneNumber(String cellNumber) {
        String cellPattern = "^\\+27[0-9]{9}$";
        return Pattern.matches(cellPattern, cellNumber);
    }
    
    /**
     * Register a new user
     * This matches the method call in QuickChatApp:
     * loginSystem.registerUser(username, password, cellNumber, firstName, lastName)
     */
    public String registerUser(String username, String password, String cellNumber, 
                               String firstName, String lastName) {
        // Check each validation
        boolean validUsername = checkUserName(username);
        boolean validPassword = checkPasswordComplexity(password);
        boolean validCell = checkCellPhoneNumber(cellNumber);
        
        // Return appropriate error message
        if (!validUsername) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        } else if (!validPassword) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        } else if (!validCell) {
            return "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
        } else {
            // Store the user information
            this.storedUsername = username;
            this.storedPassword = password;
            this.storedCellNumber = cellNumber;
            this.firstName = firstName;
            this.lastName = lastName;
            return "User successfully registered!";
        }
    }
    
    /**
     * Login user with stored credentials
     */
    public boolean loginUser(String username, String password) {
        return this.storedUsername.equals(username) && this.storedPassword.equals(password);
    }
    
    /**
     * Return login status message
     */
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Login failed. Invalid username or password.";
        }
    }
    
    // Getter methods
    public String getStoredUsername() { return storedUsername; }
    public String getStoredPassword() { return storedPassword; }
    public String getStoredCellNumber() { return storedCellNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    
    
}
