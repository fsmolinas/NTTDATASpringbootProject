/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 *
 * @author fsmol
 */
public class ClientTest {
    @Test
    void testAllArgsConstructor() {
        Client client = new Client(
                "Ferney",
                "Sadid",
                "Molina",
                "Sánchez",
                "+573166098554",
                "Calle 6B # 80G - 95 APTO 305",
                "Bogotá"
        );

        assertEquals("Ferney", client.getFirstName());
        assertEquals("Sadid", client.getSecondName());
        assertEquals("Molina", client.getFirstLastName());
        assertEquals("Sánchez", client.getSecondLastName());
        assertEquals("+573166098554", client.getPhone());
        assertEquals("Calle 6B # 80G - 95 APTO 305", client.getAddress());
        assertEquals("Bogotá", client.getCity());
    }

    @Test
    void testSettersAndGetters() {
        Client client = new Client();

        client.setFirstName("Ana");
        client.setSecondName("Lucía");
        client.setFirstLastName("García");
        client.setSecondLastName("Pérez");
        client.setPhone("3001234567");
        client.setAddress("Carrera 10 # 15-20");
        client.setCity("Medellín");

        assertEquals("Ana", client.getFirstName());
        assertEquals("Lucía", client.getSecondName());
        assertEquals("García", client.getFirstLastName());
        assertEquals("Pérez", client.getSecondLastName());
        assertEquals("3001234567", client.getPhone());
        assertEquals("Carrera 10 # 15-20", client.getAddress());
        assertEquals("Medellín", client.getCity());
    }
}
