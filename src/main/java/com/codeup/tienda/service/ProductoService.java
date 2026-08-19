package com.codeup.tienda.service;

import com.codeup.tienda.model.Producto;
import com.codeup.tienda.repository.ProductoRepository;
import java.util.List;

public class ProductoService {

    private ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    private void validarDatosProducto(Producto producto) {

        if (producto == null) {
            throw new DatoInvalidoException("El producto no puede ser nulo.");
        }

        if (producto.getCodigo() == null || producto.getCodigo().isBlank()) {
            throw new DatoInvalidoException("El código del producto es obligatorio.");
        }

        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            throw new DatoInvalidoException("El nombre del producto es obligatorio.");
        }

        if (producto.getPrecioBase() <= 0) {
            throw new DatoInvalidoException("El precio base debe ser mayor que cero.");
        }

        if (producto.getCantidadDisponible() < 0) {
            throw new DatoInvalidoException("La cantidad disponible no puede ser negativa.");
        }
    }

    public void registrarProducto(Producto producto) {
        
        //Validar los datos
        validarDatosProducto(producto);
        String codigoNormalizado = producto.getCodigo().trim();
        producto.setCodigo(codigoNormalizado);

        //Validar que el codigo no este repetido
        if (repository.existeCodigo(codigoNormalizado)) {
            throw new DatoInvalidoException("Lo sentimos este codigo ya esta registrado.");
        }
        //Guardar
        repository.guardar(producto);
    }

    public List<Producto> listarProductos() {
        return repository.listarTodos();
    }

    public Producto buscarProducto(String codigo) {
        return repository.buscarPorCodigo(codigo);
    }

    public boolean eliminarProducto(String codigo) {
        return repository.eliminarPorCodigo(codigo);
    }

    public void actualizarProducto(Producto producto) {
        
        //Validacion datos
        validarDatosProducto(producto);
        //Normalizar codigo
        String codigoNormalizado = producto.getCodigo().trim();

        producto.setCodigo(codigoNormalizado);
        //Actualizacion
        repository.actualizar(producto);
    }

    public int obtenerCantidadProductos() {
        return repository.listarTodos().size();
    }

    public double calcularValorInventario() {

        double total = 0.0;

        for (Producto producto : repository.listarTodos()) {
            total += producto.calcularValorEnInventario();
        }

        return total;
    }
}
