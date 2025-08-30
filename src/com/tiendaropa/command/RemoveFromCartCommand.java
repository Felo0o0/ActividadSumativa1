/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.command;

import com.tiendaropa.model.Order;
import com.tiendaropa.model.Product;

/**
 * Comando concreto para eliminar un producto del carrito (orden).
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class RemoveFromCartCommand implements Command {
    
    private Order order;
    private Product product;
    
    /**
     * Constructor que recibe la orden y el producto a eliminar.
     * 
     * @param order Orden de la que se eliminara el producto
     * @param product Producto a eliminar
     */
    public RemoveFromCartCommand(Order order, Product product) {
        this.order = order;
        this.product = product;
    }
    
    /**
     * Ejecuta el comando para eliminar el producto de la orden.
     */
    @Override
    public void execute() {
        boolean removed = order.removeProduct(product);
        if (removed) {
            System.out.println("Producto '" + product.getName() + "' eliminado de la orden #" + order.getId());
        } else {
            System.out.println("El producto '" + product.getName() + "' no se encontro en la orden #" + order.getId());
        }
    }
}