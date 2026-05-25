/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.mainclass;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @BeforeEach
    public void resetStaticState() {
        // Clear static data before each test
        Message.sentMessages.clear();
        Message.totalMessagesSent = 0;
    }

    @Test
    public void testGenerateAndCheckMessageID_Length() {
        Message msg = new Message(1, "+27612345678", "Hello");
        String id = msg.getMessageID();
        assertEquals(10, id.length());
        assertTrue(msg.checkMessageID());
    }

    @Test
    public void testCheckRecipientCell_Valid() {
        Message msg = new Message(1, "+27612345678", "Hello");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }

    @Test
    public void testCheckRecipientCell_NoPlus() {
        Message msg = new Message(1, "27612345678", "Hello");
        String result = msg.checkRecipientCell();
        assertEquals(
            "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
            result
        );
    }

    @Test
    public void testCheckRecipientCell_TooManyDigits() {
        Message msg = new Message(1, "+276123456789", "Hello");
        String result = msg.checkRecipientCell();
        assertEquals(
            "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
            result
        );
    }

    @Test
    public void testCreateMessageHash_Format() {
        Message msg = new Message(5, "+27612345678", "Hello world");
        String hash = msg.getMessageHash();

        String id = msg.getMessageID();
        String expectedPrefix = id.substring(0, 2).toUpperCase();

        assertTrue(hash.startsWith(expectedPrefix + ":"));
        assertTrue(hash.contains(":5:"));
        assertTrue(hash.endsWith("HELLOWORLD"));
    }

    @Test
    public void testCheckMessageLength_WithinLimit() {
        String text = "a".repeat(250);
        Message msg = new Message(1, "+27612345678", text);
        String result = msg.checkMessageLength();
        assertEquals("Message ready to send.", result);
    }

    @Test
    public void testCheckMessageLength_TooLong() {
        String text = "a".repeat(260);
        Message msg = new Message(1, "+27612345678", text);
        String result = msg.checkMessageLength();
        assertTrue(result.startsWith("Message exceeds 250 characters by "));
    }

    @Test
    public void testSentMessage_SendOption1() {
        Message msg = new Message(1, "+27612345678", "Hello");
        String result = msg.sentMessage(1);

        assertEquals("Message successfully sent.", result);
        assertEquals(1, Message.sentMessages.size());
        assertEquals(1, msg.returnTotalMessages());
    }

    @Test
    public void testSentMessage_DisregardOption2() {
        Message msg = new Message(1, "+27612345678", "Hello");
        String result = msg.sentMessage(2);

        assertEquals("Press 0 to delete the message.", result);
        assertTrue(Message.sentMessages.isEmpty());
        assertEquals(0, msg.returnTotalMessages());
    }

    @Test
    public void testSentMessage_StoreOption3() {
        Message msg = new Message(1, "+27612345678", "Hello");
        String result = msg.sentMessage(3);

        assertEquals("Message successfully stored.", result);
        assertEquals(0, msg.returnTotalMessages());
    }

    @Test
    public void testSentMessage_InvalidOption() {
        Message msg = new Message(1, "+27612345678", "Hello");
        String result = msg.sentMessage(9);

        assertEquals("Invalid option selected.", result);
    }

    @Test
    public void testPrintMessages_NoMessages() {
        Message msg = new Message(1, "+27612345678", "Hello");
        String output = msg.printMessages();
        assertEquals("No messages sent yet.", output);
    }

    @Test
    public void testPrintMessages_WithMessages() {
        Message msg1 = new Message(1, "+27612345678", "Hello");
        Message msg2 = new Message(2, "+27612345679", "World");

        msg1.sentMessage(1);
        msg2.sentMessage(1);

        String output = msg1.printMessages();

        assertTrue(output.contains(msg1.getMessageID()));
        assertTrue(output.contains(msg2.getMessageID()));
        assertTrue(output.contains("Recipient    : +27612345678"));
        assertTrue(output.contains("Recipient    : +27612345679"));
    }

    @Test
    public void testGetters() {
        Message msg = new Message(3, "+27612345678", "Test message");
        assertEquals(3, msg.getMessageNumber());
        assertEquals("+27612345678", msg.getRecipient());
        assertEquals("Test message", msg.getMessage());
        assertNotNull(msg.getMessageID());
        assertNotNull(msg.getMessageHash());
    }
}