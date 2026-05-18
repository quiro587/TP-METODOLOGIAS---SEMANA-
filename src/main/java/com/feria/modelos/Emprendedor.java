package com.feria.modelos;

import java.util.ArrayList;
import java.util.List;

public class Emprendedor {

    // REFACTOR: Nombres claros y atributos privados (Encapsulamiento)
    private String nombre;
    private String identificador;
    private String telefono;
    private String email;
    private String categoria;
    private List<Producto> productos;

    public Emprendedor(String nombre, String identificador, String telefono, String email, String categoria) {
        this.nombre = nombre;
        this.identificador = identificador;
        this.telefono = telefono;
        this.email = email;
        this.categoria = categoria;
        this.productos = new ArrayList<>();
    }

    // Métodos de acceso controlados (Getters y Setters)
    public String getNombre() { return nombre; }
    public String getIdentificador() { return identificador; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getCategoria() { return categoria; }
    
    // Devolvemos una copia de la lista para evitar manipulaciones externas dañinas
    public List<Producto> getProductos() { return new ArrayList<>(productos); }

    public void agregarProducto(Producto p) {
        if (p != null) {
            productos.add(p);
        }
    }

    // REFACTOR: SRP. Solo arma el string base. No calcula validaciones internamente.
    public String obtenerResumenInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Emprendedor: ").append(nombre).append("\n");
        info.append("ID: ").append(identificador).append("\n");
        info.append("Contacto: ").append(telefono).append(" | ").append(email).append("\n");
        info.append("Categoría: ").append(categoria).append("\n");
        info.append("Productos:\n");
        for (Producto p : productos) {
            info.append("  - ").append(p.getNombre()).append(" ($").append(p.getPrecio()).append(")\n");
        }
        return info.toString();
    }

    // REFACTOR: Ajuste de tipo de retorno a double para evitar pérdidas de precisión monetaria
    public double calcularValorTotalStock() {
        double total = 0;
        for (Producto p : productos) {
            total += p.valorTotal();
        }
        return total;
    }
}