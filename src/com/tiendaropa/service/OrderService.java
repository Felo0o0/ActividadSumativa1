/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.service;

import com.tiendaropa.factory.ExpressOrderFactory;
import com.tiendaropa.factory.OrderFactory;
import com.tiendaropa.factory.PickupOrderFactory;
import com.tiendaropa.factory.StandardOrderFactory;
import com.tiendaropa.model.Order;
import com.tiendaropa.model.User;
import com.tiendaropa.singleton.DiscountManager;

/**
 * Servicio que utiliza el DiscountManager y OrderFactory para gestionar ordenes.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class OrderService {
    
    private DiscountManager discountManager;
    private OrderFactory standardOrderFactory;
    private OrderFactory expressOrderFactory;
    private OrderFactory pickupOrderFactory;
    
    /**
     * Constructor que inicializa el gestor de descuentos y las fabricas de ordenes.
     */
    public OrderService() {
        this.discountManager = DiscountManager.getInstance();
        this.standardOrderFactory = new StandardOrderFactory();
        this.expressOrderFactory = new ExpressOrderFactory();
        this.pickupOrderFactory = new PickupOrderFactory();
    }
    
    /**
     * Crea una orden estandar para el usuario especificado.
     * 
     * @param user Usuario que realiza la orden
     * @return Nueva orden estandar
     */
    public Order createStandardOrder(User user) {
        return standardOrderFactory.createOrder(user);
    }
    
    /**
     * Crea una orden express para el usuario especificado.
     * 
     * @param user Usuario que realiza la orden
     * @return Nueva orden express
     */
    public Order createExpressOrder(User user) {
        return expressOrderFactory.createOrder(user);
    }
    
    /**
     * Crea una orden de recogida para el usuario especificado.
     * 
     * @param user Usuario que realiza la orden
     * @return Nueva orden de recogida
     */
    public Order createPickupOrder(User user) {
        return pickupOrderFactory.createOrder(user);
    }
    
    /**
     * Aplica un descuento a una orden segun el tipo de descuento.
     * 
     * @param order Orden a la que se aplicara el descuento
     * @param discountType Tipo de descuento a aplicar
     * @return Precio con descuento aplicado
     */
    public double applyDiscountToOrder(Order order, String discountType) {
        double originalPrice = order.getTotalPrice();
        double discountedPrice = discountManager.applyDiscount(originalPrice, discountType);
        order.setTotalPrice(discountedPrice);
        return discountedPrice;
    }
    
    /**
     * Demuestra el patron Factory creando diferentes tipos de ordenes.
     * 
     * @param user Usuario para las ordenes de demostracion
     */
    public void demonstrateFactoryPattern(User user) {
        System.out.println("=== DEMOSTRACION DEL PATRON FACTORY ===");
        
        System.out.println("1. Creando orden estandar:");
        Order standardOrder = createStandardOrder(user);
        
        System.out.println("\n2. Creando orden express:");
        Order expressOrder = createExpressOrder(user);
        
        System.out.println("\n3. Creando orden de recogida:");
        Order pickupOrder = createPickupOrder(user);
        
        System.out.println("\nCada tipo de orden fue creado utilizando su propia fabrica.");
    }
}