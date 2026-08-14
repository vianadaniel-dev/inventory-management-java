
package com.codeup.tienda.service;

import com.codeup.tienda.model.Producto;

import com.codeup.tienda.repository.ProductoRepository;

public class ProductoService {
    
    private ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    
    public void registrarProducto(Producto producto){
        //Validar los datos
        //Validar vodigo
        if (producto.getCodigo().isBlank()){
            throw new DatoInvalidoException("Lo sentimos campo no diligenciado o invalido");
        }
        
        if (producto.getNombre().isBlank()){
            throw new DatoInvalidoException("Lo sentimos no hemos recibido un nombre valido, intenta de nuevo.");
        }
        
        if (producto.getPrecioBase() <= 0){
            throw new DatoInvalidoException("Lo sentimos numero invalido, intenta de nuevo con un numero mayor a 0.");
        }
        
        if (producto.getCantidadDisponible() < 0){
            throw new DatoInvalidoException("Porfavor ingrese un numero de cantidad valido");
        }
        
        
        //Validar que el codigo no este repetido
        
        if(repository.existeCodigo(producto.getCodigo())){
            throw new DatoInvalidoException("Lo sentimos este codigo ya esta registrado.");
        }
        
        
        repository.guardar(producto);
        
        
        //Guardar
    }
}
