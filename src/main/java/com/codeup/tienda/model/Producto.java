/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.tienda.model;

/**
 *
 * @author unknown
 */
public abstract class Producto {

    private String codigo;
    private String nombre;
    private double precioBase;
    private int cantidadDisponible;
    private boolean activo;

    public Producto(String codigo, String nombre, double precioBase, int cantidadDisponible, boolean activo) {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecioBase(precioBase);
        setCantidadDisponible(cantidadDisponible);
        setActivo(activo);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        if (precioBase < 0){
            throw new MenorQueCeroException("El precio base debe ser mayor que cero.");
        }
        this.precioBase = precioBase;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        if (cantidadDisponible < 0 ){
            throw new MenorQueCeroException("La cantidad disponible no puede ser negativa.");
        }
        this.cantidadDisponible = cantidadDisponible;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    public abstract double calcularPrecioFinal();
    
    public double calcularValorEnInventario(){
        return calcularPrecioFinal() * getCantidadDisponible();
    }
    
    public void mostrarInformacion(){
        System.out.println("Hola soy to producto.");
        System.out.println("Codigo: " + getCodigo());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio Base: " + getPrecioBase());
        System.out.println("Cantidad Disponible " + getCantidadDisponible());
        System.out.println("Activo: " + isActivo());
    }
    
    
    
    
    
    
}
