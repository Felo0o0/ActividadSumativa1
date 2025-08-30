/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.decorator;

/**
 * Implementacion concreta del componente base para el patron Decorator.
 * Representa un descuento base sin modificaciones.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class BaseDiscount implements DiscountComponent {
    
    /**
     * Aplica el descuento base (sin descuento).
     * 
     * @param price Precio original
     * @return El mismo precio sin modificar
     */
    @Override
    public double applyDiscount(double price) {
        // No aplica ningún descuento, devuelve el precio original
        return price;
    }
}