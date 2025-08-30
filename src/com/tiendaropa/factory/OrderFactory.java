/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.factory;

import com.tiendaropa.model.Order;
import com.tiendaropa.model.User;

/**
 * Interfaz Factory para la creacion de ordenes.
 * Define el metodo comun para crear diferentes tipos de ordenes.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public interface OrderFactory {
    
    /**
     * Crea una nueva orden para el usuario especificado.
     * 
     * @param user Usuario que realiza la orden
     * @return Nueva orden creada
     */
    Order createOrder(User user);
}