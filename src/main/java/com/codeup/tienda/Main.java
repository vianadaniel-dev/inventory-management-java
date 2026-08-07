/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.codeup.tienda;

import com.codeup.tienda.model.MenorQueCeroException;
import com.codeup.tienda.model.Producto;
import com.codeup.tienda.model.ProductoFisico;

/**
 *
 * @author unknown
 */
public class Main {

    public static void main(String[] args) {
        Producto producto = new ProductoFisico("123", "product", 0, 0, true, 0, 0);
        
        try {
            producto.setCantidadDisponible(-12);            
        } catch (MenorQueCeroException e){
            
            System.out.println("Mensaje: "+ e.getMessage());
        }
    }
}
