package cl.kibernumacademy.product.service;

import java.util.ArrayList;
import java.util.List;

import cl.kibernumacademy.product.model.Product;

public class ProductManager {
    private List<Product> products = new ArrayList<>();
    private int nextId = 1;

    public Product addProduct(String nombre, String descripcion, int precio) {
        Product product = new Product(nombre, descripcion, precio);
        products.add(product);
        return product;
    }

    // Obtiene un producto por su ID
    public Product getId(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Actualiza los datos de un producto si existe
    // Se mantiene la lógica de actualización del producto si existe, 
    // sin cambiar nombres ni estructura principal.
    public boolean updateProduct(int id, String nombre, String descripcion, int precio) {
        Product product = getId(id);
        if (product != null) {
            product.setNombre(nombre);
            product.setDescripcion(descripcion);
            product.setPrecio(precio);
            product.setStatus("Actualizada");
            return true;
        }
        return false;
    }

    // Elimina un producto por ID
    // Se conserva la verificación previa antes de eliminar un producto, 
    // garantizando que solo se elimina si existe en la lista.                              
    public boolean deleteProduct(int id) {
        Product product = getId(id);
        if (product != null) {            
            return products.remove(product);
        }
        return false;
    }

    // Devuelve una copia de la lista de productos
    // Devuelve una nueva lista con los productos registrados, 
    // protegiendo la lista original contra modificaciones externas (encapsulamiento).
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    // Valida que un producto tenga datos correctos
    // Se valida que el producto tenga nombre y descripción no vacíos,
    // y un precio mayor a 0. Esto es útil para pruebas parametrizadas.
    public boolean validarProducto(Product product) {
        return product.getNombre() != null && !product.getNombre().isBlank()
            && product.getDescripcion() != null && !product.getDescripcion().isBlank()
            && product.getPrecio() > 0;
    }
}

