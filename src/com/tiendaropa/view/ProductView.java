/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.view;

import java.util.List;
import com.tiendaropa.model.Product;

/**
 * Vista para mostrar informacion de productos.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class ProductView {
    
    /**
     * Muestra los detalles de un producto.
     * 
     * @param product Producto a mostrar
     */
    public void displayProduct(Product product) {
        System.out.println("=== DETALLES DEL PRODUCTO ===");
        System.out.println(product);
    }
    
    /**
     * Muestra una lista de productos.
     * 
     * @param products Lista de productos a mostrar
     */
    public void displayProducts(List<Product> products) {
        System.out.println("=== LISTA DE PRODUCTOS ===");
        if (products.isEmpty()) {
            System.out.println("No hay productos disponibles.");
        } else {
            for (int i = 0; i < products.size(); i++) {
                System.out.println((i + 1) + ". " + products.get(i));
            }
        }
    }
}