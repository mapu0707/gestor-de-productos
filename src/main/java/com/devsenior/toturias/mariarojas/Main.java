package com.devsenior.toturias.mariarojas;

import com.devsenior.toturias.mariarojas.exceptions.ProductoNoEncontradoExcepcion;
import com.devsenior.toturias.mariarojas.service.ProductosService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Prueba del sistema del inventario");

        ProductosService servicio = new ProductosService();

        try {
            System.out.println("Inicializando inventario...");
            servicio.actualizarProductos("Camara", 24);
            System.out.println("Inventario inicializado");
        } catch (ProductoNoEncontradoExcepcion e) {
            System.out.println("x "+e.getMessage());
        }
    }
}