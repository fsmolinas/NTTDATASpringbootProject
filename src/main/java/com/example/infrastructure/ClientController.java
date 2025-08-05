/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.infrastructure;

import com.example.application.ClientService;
import com.example.application.ValidateInput;
import com.example.model.Client;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author fsmol
 */

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {
    
    private final ValidateInput validateInput;
    private final ClientService clientService;
    
    @GetMapping
    public ResponseEntity<Client> obtenerCliente(
            @RequestParam String typeDocument,
            @RequestParam String numberDocument) {

        validateInput.validateInput(typeDocument, numberDocument);

        return new ResponseEntity<>(clientService.findClient(typeDocument, numberDocument), HttpStatus.OK);
        
    }
}
