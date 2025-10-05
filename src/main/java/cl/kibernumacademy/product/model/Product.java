package cl.kibernumacademy.product.model;

import java.util.concurrent.atomic.AtomicInteger;

public class Product {
    
    //REFACTOR
    //id generado automaticamente
    //Asegura unicidad sin depender del Product Manager
    //AtomicInteger comotador
    //Thread-safe en caso de acceso concurrente (futuro)
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(1);
    //REFACTOR
    //id es final
    //Evita mutación accidental o externa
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
    //REFACTOR
    //Mantenidos setters para otros atributos.
    //Útil para operaciones tipo updateProduct()
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //REFACTOR
    //Eliminado setId(), el id debe ser inmutable una vez asignado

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