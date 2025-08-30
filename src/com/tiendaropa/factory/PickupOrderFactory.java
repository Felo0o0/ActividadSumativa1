/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.factory;

import com.tiendaropa.model.Order;
import com.tiendaropa.model.User;

/**
 * Factory concreto para crear ordenes de recogida en tienda.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class PickupOrderFactory implements OrderFactory {
    
    /**
     * Crea una nueva orden de recogida en tienda.
     * 
     * @param user Usuario que realiza la orden
     * @return Nueva orden de recogida
     */
    @Override
    public Order createOrder(User user) {
        Order order = new Order(user, "Pickup");
        System.out.println("Orden de recogida #" + order.getId() + " creada para " + user.getName());
        return order;
    }
}