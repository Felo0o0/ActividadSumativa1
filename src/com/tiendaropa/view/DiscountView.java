/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.view;

/**
 * Vista para mostrar informacion sobre descuentos.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class DiscountView {
    
    /**
     * Muestra informacion sobre un descuento aplicado.
     * 
     * @param originalPrice Precio original
     * @param discountedPrice Precio con descuento
     * @param discountType Tipo de descuento aplicado
     */
    public void displayDiscount(double originalPrice, double discountedPrice, String discountType) {
        System.out.println("=== DESCUENTO APLICADO ===");
        System.out.println("Tipo de descuento: " + discountType);
        System.out.println("Precio original: $" + String.format("%,.0f", originalPrice));
        System.out.println("Precio con descuento: $" + String.format("%,.0f", discountedPrice));
        System.out.println("Ahorro: $" + String.format("%,.0f", (originalPrice - discountedPrice)));
        double discountPercentage = ((originalPrice - discountedPrice) / originalPrice) * 100;
        System.out.println("Porcentaje de descuento: " + String.format("%.1f", discountPercentage) + "%");
    }
    
    /**
     * Muestra los tipos de descuento disponibles.
     */
    public void displayDiscountTypes() {
        System.out.println("=== TIPOS DE DESCUENTO DISPONIBLES ===");
        System.out.println("1. Descuento porcentual (10%)");
        System.out.println("2. Descuento porcentual (20%)");
        System.out.println("3. Descuento por categoria (15%)");
        System.out.println("4. Descuento por cliente frecuente (12%)");
    }
}