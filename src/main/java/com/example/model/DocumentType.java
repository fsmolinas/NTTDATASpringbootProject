/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.model;

/**
 *
 * @author fsmol
 */
public enum DocumentType {
    C, P;

    public static boolean isValid(String value) {
        for (DocumentType type : values()) {
            if (type.name().equals(value)) {
                return true;
            }
        }
        return false;
    }
}
