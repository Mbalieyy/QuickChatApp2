package com.chatapp.main;

import com.chatapp.services.Login;
import com.chatapp.models.Message;
import java.util.Scanner;
import java.util.ArrayList;

public class QuickChatApp {
    
    private static Scanner scanner = new Scanner(System.in);
    private static Login loginSystem = new Login();
    private static ArrayList<Message> sentMessages = new ArrayList<>();
    private static ArrayList<Message> storedMessages = new ArrayList<>();
    private static ArrayList<Message> disregardedMessages = new ArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("     WELCOME TO QUICKCHAT");
        System.out.println("==================================================");
        
        // REGISTRATION PHASE
        System.out.println("\n--- REGISTRATION ---");
        boolean registered = false;
        
        while (!registered) {
            System.out.print("Enter your first name: ");
            String firstName = scanner.nextLine();
            
            System.out.print("Enter your last name: ");
            String lastName = scanner.nextLine();
            
            System.out.print("Create username (must contain '_' and be 5 chars or less): ");
            String username = scanner.nextLine();
            
            System.out.print("Create password (8+ chars, 1 capital, 1 number, 1 special): ");
            String password = scanner.nextLine();
            
            System.out.print("Enter cell phone number (format: +27XXXXXXXXX): ");
            String cellNumber = scanner.nextLine();
            
            String result = loginSystem.registerUser(username, password, cellNumber, firstName, lastName);
            System.out.println(result);
            
            if (result.equals("User successfully registered!")) {
                registered = true;
                System.out.println("\n✓ Registration completed successfully!");
            } else {
                System.out.println("\n✗ Registration failed. Please try again.\n");
            }
        }
        
        // LOGIN PHASE
        System.out.println("\n--- LOGIN ---");
        int attempts = 0;
        boolean loggedIn = false;
        
        while (attempts < 3 && !loggedIn) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            
            if (loginSystem.loginUser(username, password)) {
                System.out.println(loginSystem.returnLoginStatus(username, password));
                loggedIn = true;
            } else {
                attempts++;
                System.out.println("Login failed. Attempts remaining: " + (3 - attempts));
            }
        }
        
        if (!loggedIn) {
            System.out.println("Too many failed attempts. Exiting.");
            scanner.close();
            return;
        }
        
        // MAIN MENU (PART 2)
        boolean running = true;
        while (running) {
            System.out.println("\n========================================");
            System.out.println("          QUICKCHAT MENU");
            System.out.println("========================================");
            System.out.println("1. Send Messages");
            System.out.println("2. Show Recently Sent Messages");
            System.out.println("3. Quit");
            System.out.print("Choose an option (1-3): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    sendMessages();
                    break;
                case 2:
                    System.out.println("\n📱 Coming Soon - This feature is still in development.");
                    break;
                case 3:
                    System.out.println("\nGoodbye! Thanks for using QuickChat.");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid option. Please choose 1, 2, or 3.");
            }
        }
        
        scanner.close();
    }
    
    private static void sendMessages() {
        System.out.print("\nHow many messages do you want to send? ");
        int numMessages = scanner.nextInt();
        scanner.nextLine();
        
        for (int i = 0; i < numMessages; i++) {
            System.out.println("\n========== MESSAGE " + (i + 1) + " ==========");
            
            System.out.print("Enter recipient number (+27XXXXXXXXX): ");
            String recipient = scanner.nextLine();
            
            String messageText = "";
            boolean validMessage = false;
            
            while (!validMessage) {
                System.out.print("Enter your message (max 250 characters): ");
                messageText = scanner.nextLine();
                
                if (messageText.length() > 250) {
                    int excess = messageText.length() - 250;
                    System.out.println("❌ Message exceeds 250 characters by " + excess + " characters. Please shorten your message.");
                } else {
                    System.out.println("✓ Message ready to send.");
                    validMessage = true;
                }
            }
            
            Message newMessage = new Message(i + 1, recipient, messageText);
            
            String recipientValidation = newMessage.checkRecipientCell();
            System.out.println("\n" + recipientValidation);
            
            String actionResult = newMessage.sentMessage(scanner);
            System.out.println(actionResult);
            
            if (newMessage.getStatus().equals("Sent")) {
                sentMessages.add(newMessage);
            } else if (newMessage.getStatus().equals("Stored")) {
                storedMessages.add(newMessage);
            } else if (newMessage.getStatus().equals("Disregarded")) {
                disregardedMessages.add(newMessage);
            }
            
            System.out.println(newMessage.printMessages());
        }
        
        // Display summary
        System.out.println("\n========================================");
        System.out.println("           MESSAGE SUMMARY");
        System.out.println("========================================");
        System.out.println("📤 Messages Sent: " + sentMessages.size());
        System.out.println("💾 Messages Stored: " + storedMessages.size());
        System.out.println("🗑️ Messages Disregarded: " + disregardedMessages.size());
        System.out.println("========================================");
    }
}