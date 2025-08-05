/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.exception.model;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author fsmol
 */
@Getter
@Setter
public class ErrorResponseDTO {
    private String error;
    private OffsetDateTime timestamp;
    
    public ErrorResponseDTO(String error) {
        this.error = error;
        this.timestamp = OffsetDateTime.now(ZoneOffset.of("-05:00"));
    }
}
