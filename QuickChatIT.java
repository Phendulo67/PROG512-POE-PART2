/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author User
 */
public class QuickChatIT {
    
    public QuickChatIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of main method, of class QuickChat.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        QuickChat.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordComplexity method, of class QuickChat.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        boolean expResult = false;
        boolean result = QuickChat.checkPasswordComplexity(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkPhoneNumber method, of class QuickChat.
     */
    @Test
    public void testCheckPhoneNumber() {
        System.out.println("checkPhoneNumber");
        String cellnumber = "";
        boolean expResult = false;
        boolean result = QuickChat.checkPhoneNumber(cellnumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkMessageID method, of class QuickChat.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        String messageId = "";
        boolean expResult = false;
        boolean result = QuickChat.checkMessageID(messageId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkRecipientCell method, of class QuickChat.
     */
    @Test
    public void testCheckRecipientCell() {
        System.out.println("checkRecipientCell");
        String cellNumber = "";
        String expResult = "";
        String result = QuickChat.checkRecipientCell(cellNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of createMessageHash method, of class QuickChat.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String messageId = "";
        int msgNumber = 0;
        String message = "";
        String expResult = "";
        String result = QuickChat.createMessageHash(messageId, msgNumber, message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sentMessage method, of class QuickChat.
     */
    @Test
    public void testSentMessage() {
        System.out.println("Hi mike, can you join us for dinner");
        QuickChat.Message message = null;
        String expResult = "";
        String result = QuickChat.sentMessage(message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of printMessages method, of class QuickChat.
     */
    @Test
    public void testPrintMessages() {
        System.out.println("hi keegan did you receive the payment");
        String expResult = "";
        String result = QuickChat.printMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnTotalMessagesSent method, of class QuickChat.
     */
    @Test
    public void testReturnTotalMessagesSent() {
        System.out.println("returnTotalMessagesSent");
        int expResult = 0;
        int result = QuickChat.returnTotalMessagesSent();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of storeMessage method, of class QuickChat.
     */
    @Test
    public void testStoreMessage() {
        System.out.println("storeMessage");
        QuickChat.Message message = null;
        QuickChat.storeMessage(message);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
