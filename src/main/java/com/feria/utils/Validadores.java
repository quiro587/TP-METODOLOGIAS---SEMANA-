package com.feria.utils;

import com.feria.modelos.Emprendedor;

public class Validadores {

    public static boolean emailValido(String email) {
        return email != null && email.contains("@") && email.length() >= 5;
    }

    public static boolean telefonoValido(String t) {
        return t != null && t.length() >= 8;
    }

    public static boolean validarPrecioStock(double precio, int stock) {
        return precio > 0 && stock >= 0;
    }

    // Centralización de lógica única. Utiliza los getters públicos del modelo encapsulado.
    public static boolean validarEmprendedorCompleto(Emprendedor e) {
        if (e == null) return false;
        if (!emailValido(e.getEmail())) return false;
        if (!telefonoValido(e.getTelefono())) return false;
        if (e.getNombre() == null || e.getNombre().length() < 2) return false;
        return categoriaPermitida(e.getCategoria());
    }

    public static boolean categoriaPermitida(String categoria) {
        if (categoria == null) return false;
        String[] permitidas = {"comida", "artesania", "tecnologia", "ropa"};
        for (String c : permitidas) {
            if (c.equalsIgnoreCase(categoria)) return true;
        }
        return false;
    }
}