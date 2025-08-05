/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 *
 * @author fsmol
 */
public class DocumentTypeTest {
    @Test
    void testIsValidWithValidValues() {
        assertTrue(DocumentType.isValid("C"));
        assertTrue(DocumentType.isValid("P"));
        
    }

    @Test
    void testIsValidWithInvalidValues() {
        assertFalse(DocumentType.isValid("X"));
        assertFalse(DocumentType.isValid("Passport"));
        assertFalse(DocumentType.isValid("c"));
        assertFalse(DocumentType.isValid("p"));
        assertFalse(DocumentType.isValid(""));
        assertFalse(DocumentType.isValid(null));
    }
}
