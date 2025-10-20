package com.devsenior.toturias.mariarojas.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.devsenior.toturias.mariarojas.exceptions.ProductoExistente;
import com.devsenior.toturias.mariarojas.exceptions.ProductoNoEncontradoExcepcion;
import com.devsenior.toturias.mariarojas.model.Productos;

public class ProductosService {
    private List<Productos> inventario;

    public ProductosService() {
        this.inventario = new ArrayList<>();
        verInventario();
    }

    public void verInventario() {
        inventario.add(new Productos("Computador", "Computador super potente", 45, 2000000, 20));
        inventario.add(new Productos("Celular", "iphone", 24, 6000000, 12));
        inventario.add(new Productos("Reloj deportivo", "Garmyn", 15, 1200000, 9));
    }

    // Agregar un producto al inventario

    public Productos addproducto(Productos producto)throws ProductoExistente {

        //
        if (inventario.contains(producto)) {
            throw new ProductoExistente("El producto ya existe en el inventario");
        }
        inventario.add(producto);
        System.out.println("El producto ha sido agregado con exito");
        return producto;
    }
    //buscar producto
    public Productos buscarProductos(int id) throws ProductoNoEncontradoExcepcion{
        Optional<Productos> productoEncontrado = inventario.stream()
            .filter(inventario -> inventario.getId()==id)
            .findFirst();

        if (productoEncontrado.isPresent()) {
            return productoEncontrado.get();
        }
        else{
            throw new ProductoNoEncontradoExcepcion("El producto no fue encontrado");
        }
    }

    //traer todos los productos

    public List <Productos> todosLosProductos(){
        return new ArrayList<>(inventario);
    }

    //actualizar productos

    public Productos actualizarProductos(Productos nuevoproducto, int id)throws ProductoNoEncontradoExcepcion{
        Optional<Productos> productoactualizar = inventario.stream()
        .filter(inventario -> inventario.getId()==id)
        .findFirst();

        if (productoactualizar.isPresent()) {
            Productos original = productoactualizar.get();

            original.setId(nuevoproducto.getId());
            original.setNombre(nuevoproducto.getNombre());
            original.setDescripcion(nuevoproducto.getDescripcion());
            original.setPrecio(nuevoproducto.getPrecio());
            original.setStock(nuevoproducto.getStock());
            return original;
        }
        else{
            throw new ProductoNoEncontradoExcepcion("El poducto con el id" +id + "no se puede actualizar porque no fue encontrado");
        }
    }

    //eliminar producto

    public Productos eliminaProductos(int id) throws ProductoNoEncontradoExcepcion{
        Optional<Productos> productoEliminar = inventario.stream()
        .filter(inventario -> inventario.getId()==id)
        .findFirst();

        if (productoEliminar.isPresent()) {
            Productos productoEliminado = productoEliminar.get();
            inventario.remove(productoEliminado);
            System.out.println("El producto fue eliminado con exito");
            return productoEliminado;
        }
        else{
            throw new ProductoNoEncontradoExcepcion("El producto con el id" +id+ "no fue encontrado");
        }
    }
}
