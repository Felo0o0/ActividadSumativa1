/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.controller;

import java.util.ArrayList;
import java.util.List;
import com.tiendaropa.command.AddToCartCommand;
import com.tiendaropa.command.Command;
import com.tiendaropa.command.RemoveFromCartCommand;
import com.tiendaropa.model.Order;
import com.tiendaropa.model.Product;
import com.tiendaropa.view.CartView;

/**
 * Controlador para manejar la logica del carrito de compras.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class CartController {
    
    private List<Order> orders;
    private CartView cartView;
    
    /**
     * Constructor que inicializa la lista de ordenes y la vista.
     */
    public CartController() {
        this.orders = new ArrayList<>();
        this.cartView = new CartView();
    }
    
    /**
     * Agrega una orden a la lista.
     * 
     * @param order Orden a agregar
     */
    public void addOrder(Order order) {
        orders.add(order);
    }
    
    /**
     * Obtiene la lista de ordenes.
     * 
     * @return Lista de ordenes
     */
    public List<Order> getOrders() {
        return orders;
    }
    
    /**
     * Obtiene una orden por su ID.
     * 
     * @param id ID de la orden
     * @return Orden encontrada o null si no existe
     */
    public Order getOrderById(int id) {
        for (Order order : orders) {
            if (order.getId() == id) {
                return order;
            }
        }
        return null;
    }
    
    /**
     * Agrega un producto a una orden utilizando el patron Command.
     * 
     * @param order Orden a la que se agregara el producto
     * @param product Producto a agregar
     */
    public void addProductToOrder(Order order, Product product) {
        Command command = new AddToCartCommand(order, product);
        command.execute();
        cartView.displayCart(order);
    }
    
    /**
     * Elimina un producto de una orden utilizando el patron Command.
     * 
     * @param order Orden de la que se eliminara el producto
     * @param product Producto a eliminar
     */
    public void removeProductFromOrder(Order order, Product product) {
        Command command = new RemoveFromCartCommand(order, product);
        command.execute();
        cartView.displayCart(order);
    }
    
    /**
     * Muestra los detalles de una orden especifica.
     * 
     * @param id ID de la orden a mostrar
     */
    public void showOrderDetails(int id) {
        Order order = getOrderById(id);
        if (order != null) {
            cartView.displayCart(order);
        } else {
            System.out.println("Orden no encontrada.");
        }
    }
    
    /**
     * Muestra todas las ordenes.
     */
    public void showAllOrders() {
        System.out.println("=== LISTA DE ORDENES ===");
        if (orders.isEmpty()) {
            System.out.println("No hay ordenes disponibles.");
        } else {
            for (Order order : orders) {
                System.out.println("Orden #" + order.getId() + " (" + order.getOrderType() + ") - Cliente: " + 
                                  order.getUser().getName() + " - Total: $" + String.format("%,.0f", order.getTotalPrice()));
            }
        }
    }
}