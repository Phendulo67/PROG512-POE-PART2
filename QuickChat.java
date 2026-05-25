/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

/**
 *
 * @author User
 */


import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONObject;
import org.json.JSONArray;


public class QuickChat {
    
    private static Scanner scanner = new Scanner(System.in);
    private static List<Message> sentMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;
    private static int messageCounter = 0;
    private static boolean isLoggedIn = false;
    
    // Registration variables from Part 1
    private static String firstName = "";
    private static String lastName = "";
    private static String registeredUsername = "";
    private static String registeredPassword = "";
    
    public static void main(String[] args) {
        // PART 1: Registration and Login
        if (!registrationAndLogin()) {
            System.out.println("Registration or Login failed. Exiting application.");
            return;
        }
        
        // first and last name
        System.out.println("\nWelcome to QuickChat, " + firstName + " " + lastName + "!\n");
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    sendMessages();
                    break;
                case 2:
                    System.out.println(printMessages());
                    break;
                case 3:
                    System.out.println("\nThank you for using QuickChat. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
    
    // ==================== PART 1: REGISTRATION & LOGIN ====================
    
    private static boolean registrationAndLogin() {
        System.out.println("LogIN System");
        
        // ~~Registration~~
        System.out.println("\n~~Registration~~");
        
        System.out.println("Enter First name:");
        firstName = scanner.nextLine();
        
        System.out.println("Enter Last name:");
        lastName = scanner.nextLine();
        
        // Username validation
        boolean checkUsername = false;
        while (!checkUsername) {
            System.out.println("Username must contain the following:");
            System.out.println("Username must contain five characters and an underscore");
            System.out.println("Enter Username:");
            String username = scanner.nextLine();
            
            checkUsername = username.length() >= 5 && username.contains("_");
            
            if (checkUsername) {
                registeredUsername = username;
                System.out.println("Username successfully captured.");
            } else {
                System.out.println("Username is not correctly formatted, make sure that username has an underscore and is at least five characters long.");
            }
        }
        
        // Password validation
        boolean checkPasswordComplexity = false;
        while (!checkPasswordComplexity) {
            System.out.println("Password must contain a capital letter, a number, a special character and be at least 8 characters long");
            System.out.println("Enter Password:");
            String password = scanner.nextLine();
            
            if (checkPasswordComplexity(password)) {
                registeredPassword = password;
                System.out.println("Password successfully captured.");
                checkPasswordComplexity = true;
            } else {
                System.out.println("Password is not correctly formatted, try again.");
            }
        }
        
        // Phone number validation
        System.out.println("Enter Cell Phone Number:");
        String cellnumber = scanner.nextLine();
        
        if (!checkPhoneNumber(cellnumber)) {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            return false;
        }
        System.out.println("Cell phone number successfully added.");
        
        // ~~Login~~
        System.out.println("\n~~~ Login ~~~~");
        
        boolean loggedIn = false;
        int loginAttempts = 0;
        while (!loggedIn && loginAttempts < 50) {
            System.out.println("Enter Username:");
            String loginUser = scanner.nextLine();
            
            System.out.println("Enter Password:");
            String loginPass = scanner.nextLine();
            
            if (loginUser.equals(registeredUsername) && loginPass.equals(registeredPassword)) {
                System.out.println("Login successful, Welcome back " + firstName + " " + lastName);
                loggedIn = true;
                isLoggedIn = true;
            } else {
                loginAttempts++;
                System.out.println("Incorrect username or password. Attempts left: " + (50 - loginAttempts));
            }
        }
        
        return isLoggedIn;
    }
    
    // Password validation method
    public static boolean checkPasswordComplexity(String password) {
        if (password.length() < 8) {
            return false;
        }
        
        boolean hasUppercase = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            
            if (Character.isUpperCase(ch)) {
                hasUppercase = true;
            } else if (Character.isDigit(ch)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(ch)) {
                hasSpecial = true;
            }
        }
        
        return hasUppercase && hasNumber && hasSpecial;
    }
    
    // Phone number validation method
    public static boolean checkPhoneNumber(String cellnumber) {
        String pattern = "^\\+\\d{1,3}\\d{9,10}$";
        return cellnumber.matches(pattern);
    }
    
    // ==================== PART 2: QUICKCHAT ====================
    
    private static void displayMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
        System.out.println("=====================");
    }
    
    private static void sendMessages() {
        if (!isLoggedIn) {
            System.out.println("You must be logged in to send messages.");
            return;
        }
        
        int numMessages = getIntInput("How many messages do you wish to enter? ");
        
        for (int i = 0; i < numMessages; i++) {
            System.out.println("\n--- Message " + (i + 1) + " of " + numMessages + " ---");
            
            // Generate unique message ID
            String messageId = generateMessageId();
            System.out.println("Generated Message ID: " + messageId);
            
            messageCounter++;
            
            // Get recipient
            String recipient = "";
            while (true) {
                System.out.print("Enter recipient cell number (with international code, max 10 chars): ");
                recipient = scanner.nextLine().trim();
                recipient = checkRecipientCell(recipient);
                if (!recipient.startsWith("Error")) {
                    break;
                }
                System.out.println(recipient);
            }
            
            // Get message content
            String messageContent = "";
            while (true) {
                System.out.print("Enter message (max 250 characters): ");
                messageContent = scanner.nextLine();
                if (messageContent.length() <= 250) {
                    System.out.println("Message captured");
                    break;
                }
                System.out.println("Please enter a message of less than 250 characters.");
            }
            
            // message Hash
            String messageHash = createMessageHash(messageId, messageCounter, messageContent);
            System.out.println("Message Hash: " + messageHash);
            
            // message Object
            Message message = new Message(messageId, messageCounter, recipient, messageContent, messageHash);
            
            // Send/Store/Delete options
            String result = sentMessage(message);
            System.out.println(result);
            
            // Display full message details if sent or stored
            if (result.contains("successfully sent") || result.contains("successfully stored")) {
                System.out.println("\n--- Message Details ---");
                System.out.println("Message ID: " + message.getMessageId());
                System.out.println("Message Hash: " + message.getMessageHash());
                System.out.println("Recipient: " + message.getRecipient());
                System.out.println("Message: " + message.getMessage());
                System.out.println("----------------------");
            }
        }
        
        // Display total messages sent
        System.out.println("\n=== Total Messages Sent: " + returnTotalMessagesSent() + " ===\n");
    }
    
    /**
     * Boolean: checkMessageID()
    
     */
    public static boolean checkMessageID(String messageId) {
        return messageId != null && messageId.length() <= 10;
    }
    
    /**
     * String: checkRecipientCell()
     
     */
    public static String checkRecipientCell(String cellNumber) {
        if (cellNumber == null || cellNumber.isEmpty()) {
            return "Error: Cell number cannot be empty.";
        }
        if (cellNumber.length() > 12) {
            return "Error: Cell number must not exceed 10 characters.";
        }
        // Check if it starts with '+' (international code indicator)
        if (!cellNumber.startsWith("+")) {
            return "Error: Cell number must start with an international code (e.g., +1, +27).";
        }
        return cellNumber;
    }
    
    /**
     * String: createMessageHash()
     // Creates and returns the Message 
     */
    public static String createMessageHash(String messageId, int msgNumber, String message) {
        // Get first two characters of message ID (assuming they are numbers)
        String firstTwo = messageId.substring(0, Math.min(2, messageId.length()));
        
        // Get first and last words
        String[] words = message.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        
        // Format: firstTwo:msgNumber:firstWordLastWord
        return firstTwo + ":" + msgNumber + ":" + firstWord + lastWord;
    }
    
    /**
     * String: sentMessage()
     //Allows the user to choose if they want to send, store, or disregard the message.
     */
    public static String sentMessage(Message message) {
        System.out.println("\n--- Message Options ---");
        System.out.println("1) Send Message");
        System.out.println("2) Store Message to send later");
        System.out.println("0) Delete Message");
        System.out.print("Choose an option: ");
        
        int choice = getIntInput("");
        
        switch (choice) {
            case 1:
                sentMessages.add(message);
                totalMessagesSent++;
                return "Message successfully sent";
            case 2:
                storeMessage(message);
                return "Message successfully stored";
            case 0:
                return "Message disregarded.";
            default:
                return "Invalid option. Message disregarded.";
        }
    }
    
    /**
     //String: printMessages()
     //Returns all the messages sent while the program is running.
     */
    public static String printMessages() {
        if (sentMessages.isEmpty()) {
            return "\nNo messages have been sent.\n";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== SENT MESSAGES ===\n");
        for (Message msg : sentMessages) {
            sb.append("ID: ").append(msg.getMessageId())
              .append(" | Hash: ").append(msg.getMessageHash())
              .append(" | To: ").append(msg.getRecipient())
              .append(" | Message: ").append(msg.getMessage())
              .append("\n");
        }
        sb.append("=====================\n");
        return sb.toString();
    }
    
    /**
     
     // Returns the total number of messages sent.
     */
    public static int returnTotalMessagesSent() {
        return totalMessagesSent;
    }
    
    /**
     //Json section)
     */
    public static void storeMessage(Message message) {
        try {
            JSONObject jsonMessage = new JSONObject();
            jsonMessage.put("messageId", message.getMessageId());
            jsonMessage.put("numMessagesSent", message.getNumMessagesSent());
            jsonMessage.put("recipient", message.getRecipient());
            jsonMessage.put("message", message.getMessage());
            jsonMessage.put("messageHash", message.getMessageHash());
            
            FileWriter writer = new FileWriter("stored_messages.json", true);
            writer.write(jsonMessage.toString(4) + "\n");
            writer.close();
            System.out.println("Message stored to JSON file.");
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }
    
    // ==================== HELPER METHODS ====================
    
    private static String generateMessageId() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
    
    private static int getIntInput(String prompt) {
        if (!prompt.isEmpty()) {
            System.out.print(prompt);
        }
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
    
    // ==================== MESSAGE CLASS ====================
    
    public static class Message {
        private String messageId;
        private int numMessagesSent;
        private String recipient;
        private String message;
        private String messageHash;
        
        public Message(String messageId, int numMessagesSent, String recipient, 
                      String message, String messageHash) {
            this.messageId = messageId;
            this.numMessagesSent = numMessagesSent;
            this.recipient = recipient;
            this.message = message;
            this.messageHash = messageHash;
        }
        
        // Getters
        public String getMessageId() { return messageId; }
        public int getNumMessagesSent() { return numMessagesSent; }
        public String getRecipient() { return recipient; }
        public String getMessage() { return message; }
        public String getMessageHash() { return messageHash; }
        
        // Setters
        public void setMessageId(String messageId) { this.messageId = messageId; }
        public void setNumMessagesSent(int numMessagesSent) { this.numMessagesSent = numMessagesSent; }
        public void setRecipient(String recipient) { this.recipient = recipient; }
        public void setMessage(String message) { this.message = message; }
        public void setMessageHash(String messageHash) { this.messageHash = messageHash; }
    }
}
