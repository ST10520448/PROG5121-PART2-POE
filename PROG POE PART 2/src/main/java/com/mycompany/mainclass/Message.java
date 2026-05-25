package com.mycompany.mainclass;

import java.util.Random;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class Message {

    //Class level Fields that are declared in the class
    String messageID;
    int messageNumber;
    String recipient;
    String message;
    String messageHash;

    //Store all messages that are sent in a list
    static ArrayList<Message> sentMessages = new ArrayList<>();
    static int totalMessagesSent = 0;
    
    //Builds the details of the message when created
    public Message(int messageNumber, String recipient, String message) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }

    // Creates 10 random digit Message ID 
    private String generateMessageID() {
        Random rand = new Random();
        String id = "";
        for (int i = 0; i < 10; i++) {
            id += rand.nextInt(10);
        }
        return id;
    }

     // Method checks that the message ID is not more than 10 characters long.     
    public boolean checkMessageID() {
        boolean valid = false;

        //Method creates a loop through each character to count length
        int count = 0;
        for (int i = 0; i < messageID.length(); i++) {
            count++;
        }

        if (count <= 10) {
            valid = true;
        }

        return valid;
    }

     // Method checks that the recipient cell number starts with +
      //and contains no more than 10 digits after the code.     
    public String checkRecipientCell() {
        // Check if first character is +
        if (recipient.charAt(0) != '+') {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }

        // Method counts digits after + using a loop
        int digitCount = 0;
        for (int i = 1; i < recipient.length(); i++) {
            if (Character.isDigit(recipient.charAt(i))) {
                digitCount++;
            }
        }

        if (digitCount > 10) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }

        return "Cell phone number successfully captured.";
    }

     // Method creates and returns the Message Hash.
     //Format: first two digits of ID : message number : FIRSTWORDLASTWORD 
    public String createMessageHash() {
        // First two digits of message ID
        String firstTwo = messageID.substring(0, 2);

        // Get first and last word of message
        String[] words = message.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        // Build hash
        String hash = firstTwo + ":" + messageNumber + ":" + firstWord + lastWord;

        // Method converts to uppercase using a loop
        String hashUpper = "";
        for (int i = 0; i < hash.length(); i++) {
            hashUpper += Character.toUpperCase(hash.charAt(i));
        }

        return hashUpper;
    }
  
     // Checks message length and returns appropriate message.     
    public String checkMessageLength() {
        int length = 0;

        // Count characters using a loop
        for (int i = 0; i < message.length(); i++) {
            length++;
        }

        if (length <= 250) {
            return "Message ready to send.";
        } else {
            int excess = length - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }

     // Allows user to send, store or disregard the message.
    public String sentMessage(int choice) {
        if (choice == 1) {
            sentMessages.add(this);
            totalMessagesSent++;
            return "Message successfully sent.";
        } else if (choice == 2) {
            return "Press 0 to delete the message.";
        } else if (choice == 3) {
            storeMessage();
            return "Message successfully stored.";
        } else {
            return "Invalid option selected.";
        }
    }
    
     // Returns all messages sent when we run the program. 
    public String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }

        String output = "";
        for (int i = 0; i < sentMessages.size(); i++) {
            Message m = sentMessages.get(i);
            output += "\n─────────────────────────────\n";
            output += "Message ID   : " + m.messageID + "\n";
            output += "Message Code : " + m.messageHash + "\n";
            output += "Recipient    : " + m.recipient + "\n";
            output += "Message      : " + m.message + "\n";
        }
        return output;
    }

     // Returns the total number of all messages that had been sent.
    public int returnTotalMessages() {
        return totalMessagesSent;
    }
    
 //Stores and saves the message into a JSON file.
 //Reference: https://code.google.com/archive/p/json-simple/
 public void storeMessage() {
    JSONObject messageObj = new JSONObject();
    messageObj.put("messageID", messageID);
    messageObj.put("messageNumber", messageNumber);
    messageObj.put("recipient", recipient );
    messageObj.put("message", message);
    messageObj.put("messageHash", messageHash);

    JSONArray messageList = new JSONArray();
    messageList.add(messageObj);

    try (FileWriter file = new FileWriter("stored_messages.json", true)) {
        file.write(messageList.toJSONString());
        file.write("\n");
        file.flush();
        System.out.println("Message successfully stored in JSON file.");
    } catch (IOException e) {
        System.out.println("Error storing message: " + e.getMessage());
    }
}

    
    public String getMessageID()   { return messageID; }
    public String getRecipient()   { return recipient; }
    public String getMessage()     { return message; }
    public String getMessageHash() { return messageHash; }
    public int getMessageNumber()  { return messageNumber; }

}