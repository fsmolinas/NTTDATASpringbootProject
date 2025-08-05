/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.exception.model;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

/**
 *
 * @author fsmol
 */
class ErrorResponseDTOTest {
    @Test
    void shouldSetErrorAndTimestampCorrectly() {
        String errorMessage = "Error de prueba";

        ErrorResponseDTO response = new ErrorResponseDTO(errorMessage);

        assertThat(response.getError()).isEqualTo(errorMessage);
        assertThat(response.getTimestamp()).isNotNull();
        assertThat(response.getTimestamp().getOffset()).isEqualTo(ZoneOffset.of("-05:00"));
    }

    @Test
    void shouldAllowSettingNewError() {
        ErrorResponseDTO response = new ErrorResponseDTO("Inicial");
        response.setError("Nuevo error");

        assertThat(response.getError()).isEqualTo("Nuevo error");
    }

    @Test
    void shouldAllowSettingNewTimestamp() {
        OffsetDateTime customTimestamp = OffsetDateTime.now(ZoneOffset.UTC);
        ErrorResponseDTO response = new ErrorResponseDTO("Error");
        response.setTimestamp(customTimestamp);

        assertThat(response.getTimestamp()).isEqualTo(customTimestamp);
    }
}
