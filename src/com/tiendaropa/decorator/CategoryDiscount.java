/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.decorator;

import com.tiendaropa.model.Product;

/**
 * Decorador concreto que aplica un descuento basado en la categoria del producto.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class CategoryDiscount extends DiscountDecorator {
    
    private String category;
    private double percentage;
    
    /**
     * Constructor que recibe el componente a decorar, la categoria y el porcentaje.
     * 
     * @param component Componente de descuento a decorar
     * @param category Categoria a la que se aplica el descuento
     * @param percentage Porcentaje de descuento a aplicar (entre 0 y 100)
     */
    public CategoryDiscount(DiscountComponent component, String category, double percentage) {
        super(component);
        this.category = category;
        this.percentage = percentage;
    }
    
    /**
     * Aplica el descuento si el producto pertenece a la categoria especificada.
     * 
     * @param price Precio original
     * @param product Producto al que se aplica el descuento
     * @return Precio con descuento aplicado
     */
    public double applyDiscount(double price, Product product) {
        double discountedPrice = component.applyDiscount(price);
        
        if (product.getCategory().equals(category)) {
            return discountedPrice * (1 - percentage / 100);
        }
        
        return discountedPrice;
    }
    
    /**
     * Implementacion del metodo de la interfaz.
     * Este metodo no considera la categoria, solo aplica el descuento base.
     * 
     * @param price Precio original
     * @return Precio con descuento aplicado
     */
    @Override
    public double applyDiscount(double price) {
        return component.applyDiscount(price);
    }
}