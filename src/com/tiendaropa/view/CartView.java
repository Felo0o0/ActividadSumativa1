/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.view;

import com.tiendaropa.model.Order;

/**
 * Vista para mostrar informacion del carrito de compras (orden).
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class CartView {
    
    /**
     * Muestra los detalles de una orden (carrito).
     * 
     * @param order Orden a mostrar
     */
    public void displayCart(Order order) {
        System.out.println("=== DETALLES DEL CARRITO ===");
        System.out.println(order);
    }
    
    /**
     * Muestra un mensaje de confirmacion al agregar un producto al carrito.
     * 
     * @param productName Nombre del producto agregado
     * @param orderId ID de la orden
     */
    public void displayProductAdded(String productName, int orderId) {
        System.out.println("Producto '" + productName + "' agregado al carrito de la orden #" + orderId);
    }
    
    /**
     * Muestra un mensaje de confirmacion al eliminar un producto del carrito.
     * 
     * @param productName Nombre del producto eliminado
     * @param orderId ID de la orden
     */
    public void displayProductRemoved(String productName, int orderId) {
        System.out.println("Producto '" + productName + "' eliminado del carrito de la orden #" + orderId);
    }
}