/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.application.impl;

import com.example.exception.application.InvalidInputException;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

/**
 *
 * @author fsmol
 */
class ValidateInputImplTest {
        private final ValidateInputImpl validateInput = new ValidateInputImpl();

    @Test
    void whenValidInput_thenNoExceptionThrown() {
        assertDoesNotThrow(() -> validateInput.validateInput("C", "123456789"));
    }

    @Test
    void whenTypeDocumentIsNull_thenThrowInvalidInputException() {
        InvalidInputException exception = assertThrows(InvalidInputException.class, () ->
                validateInput.validateInput(null, "123456789"));
        assertEquals("Tipo y número de documento son obligatorios", exception.getMessage());
    }

    @Test
    void whenNumberDocumentIsNull_thenThrowInvalidInputException() {
        InvalidInputException exception = assertThrows(InvalidInputException.class, () ->
                validateInput.validateInput("C", null));
        assertEquals("Tipo y número de documento son obligatorios", exception.getMessage());
    }

    @Test
    void whenTypeDocumentIsEmpty_thenThrowInvalidInputException() {
        InvalidInputException exception = assertThrows(InvalidInputException.class, () ->
                validateInput.validateInput(" ", "123456789"));
        assertEquals("Tipo y número de documento son obligatorios", exception.getMessage());
    }

    @Test
    void whenNumberDocumentIsEmpty_thenThrowInvalidInputException() {
        InvalidInputException exception = assertThrows(InvalidInputException.class, () ->
                validateInput.validateInput("C", "   "));
        assertEquals("Tipo y número de documento son obligatorios", exception.getMessage());
    }

    @Test
    void whenTypeDocumentIsInvalid_thenThrowInvalidInputException() {
        InvalidInputException exception = assertThrows(InvalidInputException.class, () ->
                validateInput.validateInput("X", "123456789"));
        assertEquals("Tipo de documento no válido. Solo se permiten 'C' y 'P'", exception.getMessage());
    }
}
