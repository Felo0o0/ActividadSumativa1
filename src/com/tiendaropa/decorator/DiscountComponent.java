/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.decorator;

/**
 * Interfaz Component para el patron Decorator de descuentos.
 * Define el metodo comun para todos los componentes de descuento.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public interface DiscountComponent {
    
    /**
     * Aplica un descuento al precio proporcionado.
     * 
     * @param price Precio original
     * @return Precio con descuento aplicado
     */
    double applyDiscount(double price);
}