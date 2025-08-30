/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.decorator;

/**
 * Decorador concreto que aplica un descuento porcentual al precio.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class PercentageDiscount extends DiscountDecorator {
    
    private double percentage;
    
    /**
     * Constructor que recibe el componente a decorar y el porcentaje de descuento.
     * 
     * @param component Componente de descuento a decorar
     * @param percentage Porcentaje de descuento a aplicar (entre 0 y 100)
     */
    public PercentageDiscount(DiscountComponent component, double percentage) {
        super(component);
        this.percentage = percentage;
    }
    
    /**
     * Aplica el descuento porcentual al precio despues de aplicar
     * el descuento del componente decorado.
     * 
     * @param price Precio original
     * @return Precio con descuento aplicado
     */
    @Override
    public double applyDiscount(double price) {
        double discountedPrice = component.applyDiscount(price);
        return discountedPrice * (1 - percentage / 100);
    }
}