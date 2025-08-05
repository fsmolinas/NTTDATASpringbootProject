/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.application.impl;

import com.example.application.ClientService;
import com.example.exception.application.ClientNotFoundException;
import com.example.model.Client;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 *
 * @author fsmol
 */
@Service
@Slf4j
public class ClientServiceImpl implements ClientService{

    @Override
    public Client findClient(String typeDocument, String numberDocument) {

        if (typeDocument.equals("C") && "23445322".equals(numberDocument)) {
            log.info("Client found sucessful for typeDocument {} and numberDocument {}", typeDocument, numberDocument);
            return new Client(
                    "Ferney", "Sadid", "Molina", "Sánchez",
                    "+573166098554", "Calle 6B # 80G - 95 APTO 305", "Bogotá");
        }

        log.error("Client not found for typeDocument {} and numberDocument {}", typeDocument, numberDocument);
        throw new ClientNotFoundException("Cliente no encontrado");
        }
    
}
