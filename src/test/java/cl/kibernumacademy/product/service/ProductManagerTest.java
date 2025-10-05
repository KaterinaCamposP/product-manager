
package cl.kibernumacademy.product.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

//Import necesarios para el uso de pruebas parametrizadas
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

    //FUNCION : AGREGAR PRODUCT 
    @Test
    void testAddProduct() {
        // ACT - ACTUAR
        Product product = manager.addProduct("Laptop", "Gamer PRO 100", 1000);
        // ASSUME TRUE LO UTILIZAMOS PARA COMPROBAR SI NO ENCUENTRA EL PRODUCT POR ID
        assertEquals("Laptop",product.getNombre());
        assumeTrue(product != null, "Producto no creado correctamente");
        // ASSERT - AFIRMAR
        assertThat(manager.getAllProducts(),hasItem(product));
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

    // Validación por parametros insertados CSV
    @ParameterizedTest
    @CsvSource({


            "'Laptop', 'Equipo portátil', 1500, true",         //  válido
            "'', 'Descripción válida', 1000, false",           //  nombre producto vacío
            "'Monitor', '', 1200, false",                      //  descripción vacía
            "'Teclado', 'Descripción válida', 0, false",       //  precio igual a 0
            "'Mouse', 'Descripción válida', -100, false"       //  precio negativo       
 

    })
    void testValidarProducto(String nombre, String descripcion, int precio, boolean esperado) {
        Product product = manager.addProduct(nombre, descripcion, precio);
        assertEquals(esperado, manager.validarProducto(product));
    }

}