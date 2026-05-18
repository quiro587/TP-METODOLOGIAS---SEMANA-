package com.feria.servicios;

import com.feria.modelos.*;
import com.feria.utils.Validadores;

public class Reportes {

    public String generarReportePorCategoria(GestorFeria gestor, String categoria) {
        //Usamos StringBuilder para optimizar el manejo de memoria en bucles
        StringBuilder reporte = new StringBuilder("=== REPORTE DE EMPRENDEDORES - CATEGORÍA: " + categoria + " ===\n");

        for (Emprendedor e : gestor.getEmprendedores()) {
            if (e.getCategoria().equals(categoria)) {
                // Llama al nuevo método encapsulado del modelo
                reporte.append(e.obtenerResumenInfo());
                
                //SRP. La validación se delega a la clase de utilidades correspondiente
                if (!Validadores.validarEmprendedorCompleto(e)) {
                    reporte.append("⚠️ ATENCIÓN: El emprendedor posee datos de registro inválidos.\n");
                }
                reporte.append("---\n");
            }
        }

        return reporte.toString();
    }

    public double calcularVentasTotales(GestorFeria gestor) {
        double total = 0;
        for (Venta v : gestor.getVentas()) {
            total += v.calcularTotalConDescuento();
        }
        return total;
    }

    public void imprimirResumenEjecutivo(GestorFeria gestor) {
        System.out.println("========== RESUMEN EJECUTIVO ==========");
        System.out.println("Total emprendedores: " + gestor.getEmprendedores().size());
        System.out.println("Total productos: " + gestor.getProductos().size());
        System.out.println("Total ventas: " + gestor.getVentas().size());

        // Reutiliza la lógica de calcularVentasTotales en vez de duplicar el bucle for (Principio DRY)
        double totalVentas = calcularVentasTotales(gestor);
        System.out.println("Total facturado: $" + totalVentas);

        //Reutiliza el método del gestor evitando repetir la lógica de evaluar el stock individualmente
        int emprendedoresStockBajo = gestor.getEmprendedoresConStockBajo().size();
        System.out.println("Emprendedores con stock bajo: " + emprendedoresStockBajo);
        System.out.println("=======================================");
    }
}