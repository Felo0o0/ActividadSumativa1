/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.factory;

import com.tiendaropa.model.Order;
import com.tiendaropa.model.User;

/**
 * Factory concreto para crear ordenes express (envio rapido).
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class ExpressOrderFactory implements OrderFactory {
    
    /**
     * Crea una nueva orden express.
     * 
     * @param user Usuario que realiza la orden
     * @return Nueva orden express
     */
    @Override
    public Order createOrder(User user) {
        Order order = new Order(user, "Express");
        System.out.println("Orden express #" + order.getId() + " creada para " + user.getName());
        return order;
    }
}