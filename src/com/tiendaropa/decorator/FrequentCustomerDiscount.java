/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.decorator;

import com.tiendaropa.model.User;

/**
 * Decorador concreto que aplica un descuento para clientes frecuentes.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class FrequentCustomerDiscount extends DiscountDecorator {
    
    private double percentage;
    
    /**
     * Constructor que recibe el componente a decorar y el porcentaje de descuento.
     * 
     * @param component Componente de descuento a decorar
     * @param percentage Porcentaje de descuento a aplicar (entre 0 y 100)
     */
    public FrequentCustomerDiscount(DiscountComponent component, double percentage) {
        super(component);
        this.percentage = percentage;
    }
    
    /**
     * Aplica el descuento si el usuario es un cliente frecuente.
     * 
     * @param price Precio original
     * @param user Usuario al que se aplica el descuento
     * @return Precio con descuento aplicado
     */
    public double applyDiscount(double price, User user) {
        double discountedPrice = component.applyDiscount(price);
        
        if (user.isFrequentCustomer()) {
            return discountedPrice * (1 - percentage / 100);
        }
        
        return discountedPrice;
    }
    
    /**
     * Implementacion del metodo de la interfaz.
     * Este metodo no considera si es cliente frecuente, solo aplica el descuento base.
     * 
     * @param price Precio original
     * @return Precio con descuento aplicado
     */
    @Override
    public double applyDiscount(double price) {
        return component.applyDiscount(price);
    }
}