
package com.codeup.tienda.factory;

import com.codeup.tienda.dto.DatosProductoDigital;
import com.codeup.tienda.dto.DatosProductoFisico;
import com.codeup.tienda.model.Producto;
import com.codeup.tienda.model.TipoProducto;


public class ProductoFactory {
    public Producto crearProductoFisico(DatosProductoFisico datos){
    return new ProductoFisico(datos)
    };
        
    public Producto crearProductoDigital(DatosProductoDigital datos){
    return     datos
    };
}
