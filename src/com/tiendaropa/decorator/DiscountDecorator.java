/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.decorator;

/**
 * Clase abstracta que implementa la interfaz DiscountComponent y sirve como
 * base para todos los decoradores concretos de descuento.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public abstract class DiscountDecorator implements DiscountComponent {
    
    // Componente que será decorado
    protected DiscountComponent component;
    
    /**
     * Constructor que recibe el componente a decorar.
     * 
     * @param component Componente de descuento a decorar
     */
    public DiscountDecorator(DiscountComponent component) {
        this.component = component;
    }
    
    /**
     * Metodo que debe ser implementado por las clases concretas.
     * 
     * @param price Precio original
     * @return Precio con descuento aplicado
     */
    @Override
    public abstract double applyDiscount(double price);
}