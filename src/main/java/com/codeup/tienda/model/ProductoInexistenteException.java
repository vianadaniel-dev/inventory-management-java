
package com.codeup.tienda.model;

/**
 *
 * @author unknown
 */
public class ProductoInexistenteException extends RuntimeException {
    
    public ProductoInexistenteException(String message){
        super (message);
        
    }
    
}
