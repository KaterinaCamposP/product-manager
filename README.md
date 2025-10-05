# Gestor de Productos con JUnit 🧪

Un sistema robusto de gestión de productos desarrollado aplicando **pruebas unitarias con JUnit 5**, implementando mejores prácticas de testing y metodologías ágiles.

## 📋 Descripción del Proyecto

Sistema Java diseñado para administrar productos eficientemente, implementando pruebas unitarias exhaustivas que incluyen:

- **Aserciones tradicionales** de JUnit
- **Aserciones con Hamcrest** para mayor legibilidad
- **Suposiciones** con `assumeTrue()` y `assumingThat()`
- **Pruebas parametrizadas** para múltiples escenarios
- **Ciclo de vida de tests** con `@BeforeEach` y `@AfterEach`

## 🚀 Funcionalidades Principales

### ➕ Agregar Productos
- Cada producto debe tener nombre, descripción y precio
- Almacenamiento correcto en lista de productos
- Gestión automática de identificadores únicos

### ✏️ Actualizar Productos
- Modificación de nombre, descripción o precio
- Validación de existencia previa del producto
- Actualización segura y controlada

### 🗑️ Eliminar Productos
- Eliminación por identificador único
- Verificación de existencia previa
- Gestión segura de la remoción

## 🛠️ Tecnologías Utilizadas

- **Java** - Lenguaje de programación principal
- **JUnit 5** - Framework de testing unitario
- **Hamcrest** - Biblioteca de aserciones para tests más legibles
- **Maven** - Gestión de dependencias y construcción del proyecto

### 📊 Características de Testing Implementadas
- Aserciones tradicionales de JUnit
- Aserciones con Hamcrest para mejor legibilidad
- Uso de `assumeTrue()` y `assumingThat()` para suposiciones
- Pruebas parametrizadas para múltiples escenarios
- Anotaciones `@BeforeEach` y `@AfterEach` para ciclo de vida

CICLO TDD
CÓDIGO DE ZONA ROJA 
```java
package cl.kibernumacademy.product.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

// Import necesarios para el uso de pruebas parametrizadas
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import cl.kibernumacademy.product.model.Product;
import cl.kibernumacademy.product.service.ProductManager;

public class ProductManagerTest {
    // ARRANGE - PREPARAR
    private ProductManager manager;

    @BeforeEach
    void setUp() {
        manager = new ProductManager();
    }

    @AfterEach
    void tearDown() {
        System.out.println("Finaliza un test.");
    }

    // FUNCION : AGREGAR PRODUCTO
    @Test
    void testAddProduct() {
        // ACT - ACTUAR
        Product product = manager.addProduct("Laptop", "Gamer PRO 100", 1000);
        // ASSUME TRUE LO UTILIZAMOS PARA COMPROBAR SI NO ENCUENTRA EL PRODUCT POR ID
        assertEquals("Laptop", product.getNombre());
        assumeTrue(product != null, "Producto no creado correctamente");
        // ASSERT - AFIRMAR
        assertThat(manager.getAllProducts(), hasItem(product));
    }

    // FUNCION : ACTUALIZAR PRODUCTO
    @Test
    void testUpdateProduct() {
        // ACT - ACTUAR
        Product product = manager.addProduct("Nombre", "Descripcion", 2000);
        // SE ASUME QUE ENCUENTRA PRODUCTO ANTES DE ACTUALIZARLO
        assumeTrue(product != null, "Producto no encontrado");
        boolean updated = manager.updateProduct(product.getId(), "Nombre Actualizado", "Nueva Descripcion", 3000);
        // ASSERT - AFIRMAR
        assertThat(updated, is(true));
        assertThat(product.getStatus()).isEqualTo("Actualizada");
    }

    // FUNCION : ELIMINAR PRODUCTO
    @Test
    void testDeleteProduct() {
        // ACT - ACTUAR
        Product product = manager.addProduct("Nombre", "Descripcion", 2000);
        // SE ASUME QUE ENCUENTRA PRODUCTO ANTES DE ELIMINARLO
        assumeTrue(product != null, "Producto no encontrado");
        boolean removed = manager.deleteProduct(product.getId());
        // ASSERT - AFIRMAR
        assertThat(removed, is(true));
        assertThat(manager.getAllProducts()).isEmpty();
    }

    // Validación por parámetros insertados CSV
    @ParameterizedTest
    @CsvSource({
        "'Laptop', 'Equipo portátil', 1500, true",         // válido
        "'', 'Descripción válida', 1000, false",           // nombre producto vacío
        "'Monitor', '', 1200, false",                      // descripción vacía
        "'Teclado', 'Descripción válida', 0, false",       // precio igual a 0
        "'Mouse', 'Descripción válida', -100, false"       // precio negativo
    })
    void testValidarProducto(String nombre, String descripcion, int precio, boolean esperado) {
        Product product = manager.addProduct(nombre, descripcion, precio);
        assertEquals(esperado, manager.validarProducto(product));
    }
}
```

RESULTADOS DE MVN TEST EN TERMINAL
![RESULTADOS DE MVN TEST EN TERMINAL](src/img/Terminal-Red.png)

CODIGO DE MODELO DE ZONA VERDE
```java
package cl.kibernumacademy.product.model;

public class Product {

    private int id;
    private String nombre;
    private String descripcion;
    private int precio;
    private String status;

    public Product(String nombre, String descripcion, int precio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.status = "";
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPrecio() {
        return precio;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
```
CODIGO DE MANAGER DE ZONA VERDE
```java
package cl.kibernumacademy.product.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import cl.kibernumacademy.product.model.Product;

public class ProductManager {
    private List<Product> products = new ArrayList<>();

    // Agregar producto
    public Product addProduct(String nombre, String descripcion, int precio) {
        Product product = new Product(nombre, descripcion, precio);
        products.add(product);
        return product;
    }

    // Obtener producto por ID
    public Product getId(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Actualizar producto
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

    // Eliminar producto
    public boolean deleteProduct(int id) {
        Product product = getId(id);
        if (product != null) {
            return products.remove(product);
        }
        return false;
    }

    // Obtener todos los productos
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    // Validar producto
    public boolean validarProducto(Product product) {
        return product.getNombre() != null && !product.getNombre().isBlank()
                && product.getDescripcion() != null && !product.getDescripcion().isBlank()
                && product.getPrecio() > 0;
    }
}
```
RESULTADOS DE MVN TEST EN TERMINAL
![RESULTADOS DE MVN TEST EN TERMINAL](src/img/Terminal-Green.png)

CÓDIGO DE ZONA REFACTOR - MODELO 
```java
package cl.kibernumacademy.product.model;

import java.util.concurrent.atomic.AtomicInteger;

public class Product {
    
    // REFACTOR
    // id generado automáticamente
    // Asegura unicidad sin depender del Product Manager
    // AtomicInteger como contador
    // Thread-safe en caso de acceso concurrente (futuro)
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(1);

    // REFACTOR
    // id es final
    // Evita mutación accidental o externa
    private final int id;

    private String nombre;
    private String descripcion;
    private int precio;
    private String status;

    public Product(String nombre, String descripcion, int precio) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.status = "";
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPrecio() {
        return precio;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    // REFACTOR
    // Mantenidos setters para otros atributos.
    // Útil para operaciones tipo updateProduct()
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // REFACTOR
    // Eliminado setId(), el id debe ser inmutable una vez asignado

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
```
CÓDIGO DE ZONA REFACTOR - MANAGER
 ```java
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

 ```
RESULTADOS DE MVN TEST EN TERMINAL
![RESULTADOS DE MVN TEST EN TERMINAL](src/img/Terminal-Refactor.png)
