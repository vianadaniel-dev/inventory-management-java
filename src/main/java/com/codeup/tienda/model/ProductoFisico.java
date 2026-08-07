/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.tienda.model;

/**
 *
 * @author unknown
 */
public class ProductoFisico extends Producto {

    private double peso;
    private double costoEnvio;

    public ProductoFisico(String codigo,
            String nombre,
            double precioBase,
            int cantidadDisponible,
            boolean activo,
            double peso,
            double costoEnvio) {
        super(codigo, nombre, precioBase, cantidadDisponible, activo);
        setPeso(peso);
        setCostoEnvio(costoEnvio);
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso < 0){
            throw new MenorQueCeroException("El peso debe ser mayor que cero.");
        }
        this.peso = peso;
    }

    public double getCostoEnvio() {
        return costoEnvio;
    }

    public void setCostoEnvio(double costoEnvio) {
        if (costoEnvio < 0){
            throw new MenorQueCeroException("El costo de envío no puede ser negativo.");
        }
        this.costoEnvio = costoEnvio;
    }

    @Override
    public double calcularPrecioFinal() {
        double precioFinal = getPrecioBase() + getCostoEnvio();

        if (peso > 10) {
            double recargo = (getPrecioBase() * 8) / 100;
            precioFinal += recargo;
        }
        
        return precioFinal;
      
        
    }

}
