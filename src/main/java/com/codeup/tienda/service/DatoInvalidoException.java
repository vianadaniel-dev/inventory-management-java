/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.tienda.service;

/**
 *
 * @author unknown
 */
public class DatoInvalidoException extends RuntimeException{
    public DatoInvalidoException(String message){
        super(message);
    }
}
