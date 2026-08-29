
package com.codeup.tienda.controller;

import com.codeup.tienda.dto.DatosProducto;
import com.codeup.tienda.model.TipoProducto;


public class ProductoController {

     public void crearProducto(
            String codigo,
            String nombre,
            String precio,
            String cantidad,
            TipoProducto tipo) {
     
        double precioBase = Double.parseDouble(precio);
        int cantidadDisponible = Integer.parseInt(cantidad);
        
        DatosProducto datos = new DatosProducto(codigo, nombre, precioBase, cantidadDisponible, true);
        
        switch (tipo){
            case FISICO -> {
                System.out.println("Vamos a crear un Producto Fisico");
            }
            case DIGITAL -> {
                System.out.println("Vamos a hacer un producto Digital");
            }

        }
        
     }
}

