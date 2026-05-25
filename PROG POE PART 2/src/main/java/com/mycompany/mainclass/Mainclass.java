/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainclass;

/**
 *
 * @author Tshegofatso
 */


    import java.util.Scanner;
 
public class Mainclass{
    
    public static void main(String[] args){
        
        //variables to store user registration input
        String username ;
        String password ;
        String phonenumber ;
        
        //scanner object to read user input
        Scanner input = new Scanner(System.in); 
        //login object to access all validation methods 
        Login login = new Login();
               
        //Registration Section
         //Prompt user to enter their registration details
        System.out.print("Please Enter Username: ");
        username = input.nextLine();
        System.out.print("Please Enter Password: ");
        password = input.nextLine();
        System.out.print("Enter phone Number: ");
        phonenumber = input.nextLine();
        
        //Store validation results
        boolean checkPhone = login.checkCellPhoneNumber(phonenumber);
        boolean checkUsername = login.checkUserName(username);
        boolean checkPassword = login.checkPassword(password);
        
        //check and display username validation result
        if(checkUsername){
            System.out.println("Username succesfully captured. ");
        }else{
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and five letters. ");
        }
        
        //check and display password validation result
        if(checkPassword){
            System.out.println("Password succesfully captured. ");
        }else{
            System.out.println("Password not correctly formatted, please ensure that password contains atleast eight characters. ");
        }
        
        //check and display phone number result
        if(checkPhone){
            System.out.println("Cell phone number succesfully added. ");
        }else{
            System.out.println("Cell phone number incorrectly formatted or does not contain international code. ");
        }
        
        //register user and display registration result
        String registerResult = login.registerUser(username, password, phonenumber);
        System.out.println(registerResult);
        
         //Login Section
         //Prompt user to enter their login details
         System.out.println("--Please enter login details--");
        
        //variables to store user login input
        System.out.print("Enter username: ");
        String loginUser = input.nextLine();
        System.out.print("Enter password: ");
        String loginPass = input.nextLine();
        
        //attempt login and store result
        boolean status = login.loginUser(loginUser, loginPass);
        
        //display login stats message
        System.out.print(login.returnLoginStatus(status, loginUser));

    }

public class QuickChat {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Login, promts user to enter login details
        System.out.print("Please enter username: ");
        String username = input.nextLine();

        System.out.print("Please enter password: ");
        String password = input.nextLine();

        System.out.print("Please enter South African cell phone number: ");
        String cellphone = input.nextLine();

        // Method creates Login object
        Login obj = new Login();

        // Method to store registration results
        String usernameResult = obj.checkUserName(username)
            ? "Username successfully captured."
            : "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";

        String passwordResult = Login.checkPassword(password)
            ? "Password successfully captured."
            : "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";

        String cellphoneResult = obj.checkCellPhoneNumber(cellphone)
            ? "Cell phone number successfully added."
            : "Cell phone number incorrectly formatted or does not contain international code.";

        // Print Registration Results after user eneters login details
        System.out.println("\n---Registration Results---");

        if (usernameResult.equals("Username is successfully captured.")) {
            System.out.println(usernameResult);
        } else {
            System.out.println(usernameResult);
        }

        if (passwordResult.equals("Password is successfully captured.")) {
            System.out.println(passwordResult);
        } else {
            System.out.println(passwordResult);
        }

        if (cellphoneResult.equals("Cell phone number has been added succesfully.")) {
            System.out.println(cellphoneResult);
        } else {
            System.out.println(cellphoneResult);
        }

        // Promts user to enter login details 
        System.out.println("\n---Login---");
        System.out.print("Enter your username to login: ");
        String enteredUsername = input.nextLine();

        System.out.print("Please enter password to login: ");
        String enteredPassword = input.nextLine();

        // Method is used to store login result using loginUser method
        boolean loginSuccess = obj.loginUser(enteredUsername, enteredPassword);
        String loginResult = obj.returnLoginStatus(loginSuccess, enteredUsername);

        // Method prints login result
        if (loginSuccess) {
            System.out.println(loginResult);
        } else {
            System.out.println(loginResult);
            System.out.println("Exiting application.");
            input.close();
            return;
        }

        // QuickChat Welcome
        System.out.println("\nWelcome to QuickChat.");
        System.out.print("\nHow many messages would you like to send? ");
        int numMessages = input.nextInt();
        input.nextLine();

        Message lastMessage = null;
        int menuChoice = 0;

        // Main Menu Loop
        //This loop keeps the program running until the user selects option 3 to quit 
        while (menuChoice != 3) {

            System.out.println("\n─────────────────────────────");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");
            menuChoice = input.nextInt();
            input.nextLine();

            if (menuChoice == 1) {

                for (int i = 0; i < numMessages; i++) {

                    System.out.println("\n─── Message " + (i + 1) + " of " + numMessages + " ───");

                    System.out.print("Enter recipient cell number: ");
                    String recipient = input.nextLine();

                    System.out.print("Enter your message: ");
                    String messageText = input.nextLine();

                    Message msg = new Message(i + 1, recipient, messageText);

                    String lengthResult = msg.checkMessageLength();
                    if (lengthResult.equals("Message ready to send.")) {
                        System.out.println(lengthResult);
                    } else {
                        System.out.println(lengthResult);
                    }

                    String recipientResult = msg.checkRecipientCell();
                    if (recipientResult.equals("Cell phone number successfully captured.")) {
                        System.out.println(recipientResult);
                    } else {
                        System.out.println(recipientResult);
                    }

                    System.out.println("\n─── Message Details ───");
                    System.out.println("Message ID   : " + msg.getMessageID());
                    System.out.println("Message Hash : " + msg.getMessageHash());
                    System.out.println("Recipient    : " + msg.getRecipient());
                    System.out.println("Message      : " + msg.getMessage());

                    System.out.println("\n1) Send Message");
                    System.out.println("2) Disregard Message");
                    System.out.println("3) Store Message");
                    System.out.print("Choose an option: ");
                    int sendChoice = input.nextInt();
                    input.nextLine();

                    String sendResult = msg.sentMessage(sendChoice);
                    if (sendResult.equals("Message successfully sent.")) {
                        System.out.println(sendResult);
                    } else if (sendResult.equals("Press 0 to delete the message.")) {
                        System.out.println(sendResult);
                    } else if (sendResult.equals("Message successfully stored.")) {
                        System.out.println(sendResult);
                    }

                    lastMessage = msg;
                }

                if (lastMessage != null) {
                    System.out.println("\nTotal messages sent: " + lastMessage.returnTotalMessages());
                }

            } else if (menuChoice == 2) {
                if (lastMessage != null) {
                    System.out.println(lastMessage.printMessages());
                } else {
                    System.out.println("Coming Soon.");
                }

            } else if (menuChoice == 3) {
                System.out.println("Goodbye!");
            }
        }

        input.close();
    }
}
                }    
       
    
