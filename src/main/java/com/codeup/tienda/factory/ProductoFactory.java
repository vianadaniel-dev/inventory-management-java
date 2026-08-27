
package com.codeup.tienda.factory;

import com.codeup.tienda.dto.DatosProductoDigital;
import com.codeup.tienda.dto.DatosProductoFisico;
import com.codeup.tienda.model.Producto;
import com.codeup.tienda.model.ProductoDigital;
import com.codeup.tienda.model.ProductoFisico;


public class ProductoFactory {
    public Producto crearProductoFisico(DatosProductoFisico datos){
    return new ProductoFisico(
            datos.datos().codigo(),
            datos.datos().nombre(),
            datos.datos().precioBase(),
            datos.datos().cantidadDisponible(),
            datos.datos().activo(),
            datos.peso(),
            datos.costoEnvio()
    );
    }
        
    public Producto crearProductoDigital(DatosProductoDigital datos){
    return new ProductoDigital(
            datos.tamanioArchivo(),
            datos.formato(),
            datos.datos().codigo(),
            datos.datos().nombre(),
            datos.datos().precioBase(),
            datos.datos().cantidadDisponible(),
            datos.datos().activo()
    );
    
    }
}
