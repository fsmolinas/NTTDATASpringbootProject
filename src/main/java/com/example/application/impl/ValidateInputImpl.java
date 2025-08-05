/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.application.impl;

import com.example.application.ValidateInput;
import com.example.exception.application.InvalidInputException;
import com.example.model.DocumentType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 *
 * @author fsmol
 */
@Service
@Slf4j
public class ValidateInputImpl implements ValidateInput{
    @Override
    public void validateInput(String typeDocument, String numberDocument) {
        if (isNullOrBlank(typeDocument) || isNullOrBlank(numberDocument)) {
            log.error("typeDocument and numberDocument are null or empty");
            throw new InvalidInputException("Tipo y número de documento son obligatorios");
        }

        if (!DocumentType.isValid(typeDocument)) {
            log.error("typeDocument input {} is not valid", typeDocument);
            throw new InvalidInputException("Tipo de documento no válido. Solo se permiten 'C' y 'P'");
        }
    }
    
    private boolean isNullOrBlank(String str) {
        return str == null || str.trim().isEmpty();
    }
    
}
