package com.devsenior.toturias.mariarojas.exceptions;

public class ProductoExistente extends RuntimeException{
    public ProductoExistente(String message){
        super(message);
    }
}
