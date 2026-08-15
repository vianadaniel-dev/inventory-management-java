/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.tienda.repository;

import com.codeup.tienda.model.Producto;
import com.codeup.tienda.model.ProductoInexistenteException;
import java.util.ArrayList;

/**
 *
 * @author unknown
 */
  

  public class ProductoRepository {

    private ArrayList<Producto> productos;

    public ProductoRepository() {
        this.productos = new ArrayList<>();
    }

    public void guardar(Producto producto) {
        productos.add(producto);
    }

    public ArrayList<Producto> listarTodos() {
        return productos;
    }

    public Producto buscarPorCodigo(String codigo) {
        for (Producto producto : productos) {
            if (codigo.equals(producto.getCodigo())) {
                return producto;
            }
        }

        throw new ProductoInexistenteException("Este producto no se pudo encontrar");
    }

    public boolean existeCodigo(String codigo) {
        for (Producto producto : productos){
        if (codigo.equals(producto.getCodigo())){
            return true;
        }
    }
        return false;
    }
    
    public boolean eliminarPorCodigo(String codigo) {
        
        Producto productoEncontrado = null;
        
        for (Producto producto : productos){
            if (codigo.equals(producto.getCodigo())){
                productoEncontrado = producto;
                
            }
        
        }
        
        if (productoEncontrado != null){
            productos.remove(productoEncontrado);
            return true;
        }
        
        return false;
    }
    
    public void actualizar(Producto producto){
       Producto productoEncontrado = buscarPorCodigo(producto.getCodigo());
       
       productoEncontrado.setNombre(producto.getNombre());
       productoEncontrado.setPrecioBase(producto.getPrecioBase());
       productoEncontrado.setCantidadDisponible(producto.getCantidadDisponible());
       productoEncontrado.setActivo(producto.isActivo());
    }

}

