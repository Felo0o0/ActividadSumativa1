/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.factory;

import com.tiendaropa.model.Order;
import com.tiendaropa.model.User;

/**
 * Factory concreto para crear ordenes estandar.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class StandardOrderFactory implements OrderFactory {
    
    /**
     * Crea una nueva orden estandar.
     * 
     * @param user Usuario que realiza la orden
     * @return Nueva orden estandar
     */
    @Override
    public Order createOrder(User user) {
        Order order = new Order(user, "Estandar");
        System.out.println("Orden estandar #" + order.getId() + " creada para " + user.getName());
        return order;
    }
}