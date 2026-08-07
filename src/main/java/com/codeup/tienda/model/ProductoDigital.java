/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.tienda.model;

/**
 *
 * @author unknown
 */
public class ProductoDigital extends Producto {

    private double tamanioArchivo;
    private String formato;

    public ProductoDigital(double tamanioArchivo, String formato, String codigo, String nombre, double precioBase, int cantidadDisponible, boolean activo) {
        super(codigo, nombre, precioBase, cantidadDisponible, activo);
        setTamanioArchivo(tamanioArchivo);
        setFormato(formato);
    }

    public double getTamanioArchivo() {
        return tamanioArchivo;
    }

    public void setTamanioArchivo(double tamanioArchivo) {
        
        if (tamanioArchivo < 0){
            throw new MenorQueCeroException("El tamaño del archivo debe ser mayor que cero.");
        }
        
        this.tamanioArchivo = tamanioArchivo;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        
        if (formato == null || formato.isBlank() ){
            throw new IllegalArgumentException("El formato no puede estar vacío.");
        }
        this.formato = formato;
    }

    @Override
    public double calcularPrecioFinal() {
    double precioFinal;    
    double descuento;
    
    if (getTamanioArchivo() > 5){
        descuento = 0.05;
    }
    else {
        descuento = 0.10;
    } 
    precioFinal = getPrecioBase() - getPrecioBase() * descuento;
    
    return precioFinal;
}

}
