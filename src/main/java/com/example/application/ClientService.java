/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.application;

import com.example.model.Client;

/**
 *
 * @author fsmol
 */
public interface ClientService {
    Client findClient(String typeDocument, String numberDocument);
    
}
