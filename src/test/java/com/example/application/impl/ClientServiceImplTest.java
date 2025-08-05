/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.application.impl;

import com.example.exception.application.ClientNotFoundException;
import com.example.model.Client;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

/**
 *
 * @author fsmol
 */
class ClientServiceImplTest {
    private final ClientServiceImpl clientService = new ClientServiceImpl();

    @Test
    void testFindClientSuccess() {
        String tipoDocumento = "C";
        String numeroDocumento = "23445322";

        Client client = clientService.findClient(tipoDocumento, numeroDocumento);

        assertNotNull(client);
        assertEquals("Ferney", client.getFirstName());
        assertEquals("Sadid", client.getSecondName());
        assertEquals("Molina", client.getFirstLastName());
        assertEquals("Sánchez", client.getSecondLastName());
        assertEquals("+573166098554", client.getPhone());
        assertEquals("Calle 6B # 80G - 95 APTO 305", client.getAddress());
        assertEquals("Bogotá", client.getCity());
    }

    @Test
    void testFindClientNotFound() {
        String tipoDocumento = "C";
        String numeroDocumento = "99999999";

        Exception exception = assertThrows(ClientNotFoundException.class, () -> {
            clientService.findClient(tipoDocumento, numeroDocumento);
        });

        assertEquals("Cliente no encontrado", exception.getMessage());
    }
}
