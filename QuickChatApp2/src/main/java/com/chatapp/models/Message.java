package com.chatapp.models;

import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Message {
    
    // ========== INSTANCE VARIABLES ==========
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;
    private String status;
    
    // ========== STATIC VARIABLES ==========
    private static int totalMessagesSent = 0;
    private static Random random = new Random();
    
    // ========== CONSTRUCTOR ==========
    public Message(int messageNumber, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
        this.status = "";
    }
    
    // ========== MESSAGE ID METHODS ==========
    
    /**
     * Generates a random 10-digit Message ID
     */
    private String generateMessageID() {
        long tenDigitNumber = 1000000000L + (long)(random.nextDouble() * 9000000000L);
        return String.valueOf(tenDigitNumber);
    }
    
    /**
     * Validates that Message ID is not more than 10 characters
     */
    public boolean checkMessageID() {
        return this.messageID != null && this.messageID.length() <= 10;
    }
    
    // ========== RECIPIENT VALIDATION ==========
    
    /**
     * Validates the recipient's cell phone number
     * Must start with +27 and have 9 digits after
     */
    public String checkRecipientCell() {
        if (recipient == null || recipient.isEmpty()) {
            return "Recipient number is empty.";
        }
        
        // Pattern: +27 followed by exactly 9 digits
        String cellPattern = "^\\+27[0-9]{9}$";
        
        if (recipient.matches(cellPattern)) {
            return "Valid recipient number.";
        } else {
            return "Invalid recipient number. Must start with +27 followed by 9 digits.";
        }
    }
    
    // ========== MESSAGE HASH CREATION ==========
    
    /**
     * Creates the Message Hash
     * Format: First2DigitsOfID : MessageNumber : FirstWordLastWord
     * Example: "00:0:HITHANKS"
     */
    public String createMessageHash() {
        // Get first 2 digits of message ID
        String firstTwoDigits = messageID.substring(0, 2);
        
        // Split message into words
        String[] words = messageText.trim().split("\\s+");
        
        // Get first word and last word (convert to uppercase)
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        
        // Combine first and last word
        String combinedWords = firstWord + lastWord;
        
        // Limit to maximum 10 characters
        if (combinedWords.length() > 10) {
            combinedWords = combinedWords.substring(0, 10);
        }
        
        // Return formatted hash
        return firstTwoDigits + ":" + messageNumber + ":" + combinedWords;
    }
    
    // ========== MESSAGE ACTION METHODS ==========
    
    /**
     * Allows user to choose what to do with the message
     * Options: 1=Send, 2=Store, 3=Disregard
     */
    public String sentMessage(Scanner scanner) {
        System.out.println("\n--- Message Options ---");
        System.out.println("1. Send Message");
        System.out.println("2. Store Message (to send later)");
        System.out.println("3. Disregard Message");
        System.out.print("Choose an option (1-3): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();  // Consume the newline character
        
        switch (choice) {
            case 1:
                this.status = "Sent";
                totalMessagesSent++;
                return "✓ Message successfully sent.";
                
            case 2:
                this.status = "Stored";
                storeMessageToFile();
                return "✓ Message successfully stored.";
                
            case 3:
                this.status = "Disregarded";
                return "Press 0 to delete the message.";
                
            default:
                this.status = "Disregarded";
                return "Invalid option. Message disregarded by default.";
        }
    }
    
    // ========== FILE STORAGE (NO JSON REQUIRED) ==========
    
    /**
     * Stores the message in a plain text file
     * This method does NOT require any external libraries
     */
    public void storeMessageToFile() {
        try (FileWriter file = new FileWriter("stored_messages.txt", true)) {
            file.write("========================================\n");
            file.write("MESSAGE STORED AT: " + java.time.LocalDateTime.now() + "\n");
            file.write("Message ID: " + this.messageID + "\n");
            file.write("Message Number: " + this.messageNumber + "\n");
            file.write("Recipient: " + this.recipient + "\n");
            file.write("Message: " + this.messageText + "\n");
            file.write("Message Hash: " + this.messageHash + "\n");
            file.write("Status: " + this.status + "\n");
            file.write("========================================\n\n");
            System.out.println("📁 Message saved to stored_messages.txt");
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }
    
    // ========== DISPLAY METHODS ==========
    
    /**
     * Displays all message details in formatted way
     */
    public String printMessages() {
        return "\n" + "=".repeat(40) +
               "\n📧 MESSAGE DETAILS" +
               "\n" + "=".repeat(40) +
               "\nMessage ID: " + messageID +
               "\nMessage Hash: " + messageHash +
               "\nRecipient: " + recipient +
               "\nMessage: " + messageText +
               "\nStatus: " + status +
               "\n" + "=".repeat(40);
    }
    
    // ========== STATIC METHODS ==========
    
    /**
     * Returns total number of messages sent
     */
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
    
    // ========== GETTER METHODS ==========
    
    public String getMessageID() { 
        return messageID; 
    }
    
    public String getRecipient() { 
        return recipient; 
    }
    
    public String getMessageText() { 
        return messageText; 
    }
    
    public String getMessageHash() { 
        return messageHash; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public int getMessageNumber() { 
        return messageNumber; 
    }
}