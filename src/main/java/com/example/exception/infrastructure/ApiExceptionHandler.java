/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.exception.infrastructure;

import com.example.exception.application.ClientNotFoundException;
import com.example.exception.application.InvalidInputException;
import com.example.exception.model.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 *
 * @author fsmol
 */
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotFound(ClientNotFoundException ex) {
        return new ResponseEntity<>(new ErrorResponseDTO(ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<ErrorResponseDTO> handleBadRequest(InvalidInputException ex) {
        return new ResponseEntity<>(new ErrorResponseDTO(ex.getMessage()),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleServerError(Exception ex) {
        return new ResponseEntity<>(new ErrorResponseDTO("Error interno del servidor."),HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
