/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.command;

import com.tiendaropa.model.Order;
import com.tiendaropa.model.Product;

/**
 * Comando concreto para agregar un producto al carrito (orden).
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class AddToCartCommand implements Command {
    
    private Order order;
    private Product product;
    
    /**
     * Constructor que recibe la orden y el producto a agregar.
     * 
     * @param order Orden a la que se agregara el producto
     * @param product Producto a agregar
     */
    public AddToCartCommand(Order order, Product product) {
        this.order = order;
        this.product = product;
    }
    
    /**
     * Ejecuta el comando para agregar el producto a la orden.
     */
    @Override
    public void execute() {
        order.addProduct(product);
        System.out.println("Producto '" + product.getName() + "' agregado a la orden #" + order.getId());
    }
}