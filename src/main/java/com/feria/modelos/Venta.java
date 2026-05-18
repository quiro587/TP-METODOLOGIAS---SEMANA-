package com.feria.modelos;

public class Venta {

    private String idVenta;
    private String emprendedorId;
    private String productoNombre;
    private int cantidad;
    private double precioUnitario;
    private String fecha;
    private boolean pagoRealizado;

    public Venta(String idVenta, String empId, String prodNombre, int cant, double precioUnit, String fecha) {
        this.idVenta = idVenta;
        this.emprendedorId = empId;
        this.productoNombre = prodNombre;
        this.cantidad = cant;
        this.precioUnitario = precioUnit;
        this.fecha = fecha;
        this.pagoRealizado = false;
    }

    public String getIdVenta() { return idVenta; }
    public String getEmprendedorId() { return emprendedorId; }
    public String getProductoNombre() { return productoNombre; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
    public String getFecha() { return fecha; }
    public boolean isPagoRealizado() { return pagoRealizado; }

    // Método para cambiar el estado internamente de forma segura
    public void marcarComoPagada() {
        this.pagoRealizado = true;
    }

    public double calcularTotalConDescuento() {
        double total = cantidad * precioUnitario;

        if (cantidad > 10) {
            total = total * 0.9;
        }
        if (total > 5000) {
            total = total * 0.95;
        }
        return total;
    }

    public void registrarPagoYActualizarStock(Producto p) {
        this.pagoRealizado = true;
        if (p != null) {
            p.disminuirStock(this.cantidad);
        }
        System.out.println("Pago registrado y stock actualizado");
    }

    public String generarRecibo() {
        StringBuilder recibo = new StringBuilder("=== RECIBO DE VENTA ===\n");
        recibo.append("Venta ID: ").append(idVenta).append("\n");
        recibo.append("Fecha: ").append(fecha).append("\n");
        recibo.append("Producto: ").append(productoNombre).append("\n");
        recibo.append("Cantidad: ").append(cantidad).append("\n");
        recibo.append("Precio unitario: $").append(precioUnitario).append("\n");
        recibo.append("Total con descuentos: $").append(calcularTotalConDescuento()).append("\n");
        recibo.append("Pago: ").append(pagoRealizado ? "Realizado" : "Pendiente").append("\n");
        return recibo.toString();
    }
}