package com.feria.servicios;

import com.feria.modelos.*;
import java.util.ArrayList;
import java.util.List;

public class GestorFeria {

    private final List<Emprendedor> emprendedores;
    private final List<Producto> productos;
    private final List<Venta> ventas;

    public GestorFeria() {
        this.emprendedores = new ArrayList<>();
        this.productos = new ArrayList<>();
        this.ventas = new ArrayList<>();
    }

    public List<Emprendedor> getEmprendedores() {
        return new ArrayList<>(emprendedores);
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }

    public List<Venta> getVentas() {
        return new ArrayList<>(ventas);
    }

    public void registrarEmprendedorConProductos(String nombre, String id, String telefono, 
                                                 String email, String categoria, 
                                                 List<String> nombresProductos, 
                                                 List<Double> precios, 
                                                 List<Integer> stocks) {

        if (!esInformacionValida(nombre, email)) {
            return;
        }

        Emprendedor nuevoEmprendedor = new Emprendedor(nombre, id, telefono, email, categoria);
        vincularProductosAEmprendedor(nuevoEmprendedor, nombresProductos, precios, stocks, categoria, id);

        emprendedores.add(nuevoEmprendedor);
        System.out.println("Emprendedor registrado con " + nombresProductos.size() + " productos");
    }

    private boolean esInformacionValida(String nombre, String email) {
        if (nombre == null || nombre.length() < 2) {
            System.out.println("Error: nombre inválido");
            return false;
        }
        if (email == null || !email.contains("@")) {
            System.out.println("Error: email inválido");
            return false;
        }
        return true;
    }

    private void vincularProductosAEmprendedor(Emprendedor emprendedor, List<String> nombres, 
                                               List<Double> precios, List<Integer> stocks, 
                                               String categoria, String id) {
        for (int i = 0; i < nombres.size(); i++) {
            Producto p = new Producto(nombres.get(i), precios.get(i), stocks.get(i), categoria, id);
            emprendedor.agregarProducto(p);
            productos.add(p);
        }
    }

    public void registrarVenta(String idVenta, String empId, String prodNombre, int cantidad, double precio, String fecha) {
        Producto productoEncontrado = buscarProducto(prodNombre, empId);

        if (productoEncontrado == null) {
            System.out.println("Producto no encontrado");
            return;
        }

        if (productoEncontrado.getStock() < cantidad) {
            System.out.println("Stock insuficiente");
            return;
        }

        Venta v = new Venta(idVenta, empId, prodNombre, cantidad, precio, fecha);
        ventas.add(v);

        productoEncontrado.disminuirStock(cantidad);
        System.out.println("Venta registrada. Nuevo stock: " + productoEncontrado.getStock());
    }

    private Producto buscarProducto(String prodNombre, String empId) {
        for (Producto p : productos) {
            if (p.getNombre().equals(prodNombre) && p.getEmprendedorId().equals(empId)) {
                return p;
            }
        }
        return null;
    }

    public List<Emprendedor> getEmprendedoresConStockBajo() {
        List<Emprendedor> resultado = new ArrayList<>();
        for (Emprendedor e : emprendedores) {
            if (tieneProductosConStockBajo(e)) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    private boolean tieneProductosConStockBajo(Emprendedor e) {
        for (Producto p : e.getProductos()) {
            if (p.isStockBajo()) {
                return true;
            }
        }
        return false;
    }

    public void procesarVentasPendientesYCobrar() {
        double totalRecaudado = 0;
        for (Venta v : ventas) {
            if (!v.isPagoRealizado()) {
                double monto = v.calcularTotalConDescuento();
                totalRecaudado += monto;
                v.marcarComoPagada();
                System.out.println("Cobrada venta " + v.getIdVenta() + " por $" + monto);
            }
        }
        System.out.println("Total recaudado: $" + totalRecaudado);
    }
}