/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.infrastructure;

import com.example.application.ClientService;
import com.example.application.ValidateInput;
import com.example.exception.application.ClientNotFoundException;
import com.example.exception.application.InvalidInputException;
import com.example.model.Client;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 *
 * @author fsmol
 */
@WebMvcTest(ClientController.class)
class ClientControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClientService clientService;

    @MockBean
    private ValidateInput validateInput;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void obtenerCliente_DeberiaRetornarClienteCuandoEsExitoso() throws Exception {
        String typeDocument = "C";
        String numberDocument = "23445322";

        Client client = new Client(
                "Ferney", "Sadid", "Molina", "Sánchez",
                "+573166098554", "Calle 6B # 80G - 95 APTO 305", "Bogotá"
        );

        doNothing().when(validateInput).validateInput(typeDocument, numberDocument);
        when(clientService.findClient(typeDocument, numberDocument)).thenReturn(client);

        mockMvc.perform(get("/api/clients")
                        .param("typeDocument", typeDocument)
                        .param("numberDocument", numberDocument))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Ferney"))
                .andExpect(jsonPath("$.secondName").value("Sadid"))
                .andExpect(jsonPath("$.city").value("Bogotá"));
    }

    @Test
    void obtenerCliente_DeberiaRetornar404CuandoClienteNoExiste() throws Exception {
        String typeDocument = "X";
        String numberDocument = "999999";

        doNothing().when(validateInput).validateInput(typeDocument, numberDocument);
        when(clientService.findClient(typeDocument, numberDocument))
                .thenThrow(new ClientNotFoundException("Cliente no encontrado"));

        mockMvc.perform(get("/api/clients")
                        .param("typeDocument", typeDocument)
                        .param("numberDocument", numberDocument))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Cliente no encontrado"))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void obtenerCliente_DeberiaRetornar400CuandoEntradaInvalida() throws Exception {
        String typeDocument = "";
        String numberDocument = "";

        doThrow(new InvalidInputException("Entrada inválida"))
                .when(validateInput).validateInput(typeDocument, numberDocument);

        mockMvc.perform(get("/api/clients")
                        .param("typeDocument", typeDocument)
                        .param("numberDocument", numberDocument))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Entrada inválida"))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}
