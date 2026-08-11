/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.tienda.model;

/**
 *
 * @author unknown
 */
public class ProductoInexistenteException extends RuntimeException {
    
    public ProductoInexistenteException(String message){
        super (message);
        
    }
    
}
