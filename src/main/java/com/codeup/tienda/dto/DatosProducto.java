
package com.codeup.tienda.dto;


public record DatosProducto(
        String codigo,
        String nombre, 
        double precioBase,
        int cantidadDisponible,
        boolean activo){
        
    }

