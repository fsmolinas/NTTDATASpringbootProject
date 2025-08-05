/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.exception.infrastructure;

import com.example.application.ClientService;
import com.example.application.ValidateInput;
import com.example.exception.application.ClientNotFoundException;
import com.example.exception.application.InvalidInputException;
import com.example.infrastructure.ClientController;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 *
 * @author fsmol
 */
@WebMvcTest(controllers = ClientController.class)
@Import(ApiExceptionHandler.class)
class ApiExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClientService clientService;

    @MockBean
    private ValidateInput validateInput;

    @Test
    void shouldReturn500_whenUnexpectedExceptionOccurs() throws Exception {
        doNothing().when(validateInput).validateInput(anyString(), anyString());

        when(clientService.findClient(anyString(), anyString()))
                .thenThrow(new NullPointerException("Algo salió mal"));

        mockMvc.perform(get("/api/clients")
                .param("typeDocument", "C")
                .param("numberDocument", "123456"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value("Error interno del servidor."));
    }
    
    @Test
    void shouldReturn404WhenClientNotFound() throws Exception {
        when(clientService.findClient(anyString(), anyString()))
            .thenThrow(new ClientNotFoundException("Cliente no encontrado"));

        mockMvc.perform(get("/api/clients")
                .param("typeDocument", "C")
                .param("numberDocument", "123456"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value("Cliente no encontrado"));
    }

    @Test
    void shouldReturn400WhenInputInvalid() throws Exception {
        when(clientService.findClient(anyString(), anyString()))
            .thenThrow(new InvalidInputException("Parámetros inválidos"));

        mockMvc.perform(get("/api/clients")
                .param("typeDocument", "")
                .param("numberDocument", ""))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Parámetros inválidos"));
    }

}
