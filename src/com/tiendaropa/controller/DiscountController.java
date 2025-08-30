/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.controller;

import com.tiendaropa.decorator.BaseDiscount;
import com.tiendaropa.decorator.DiscountComponent;
import com.tiendaropa.decorator.PercentageDiscount;
import com.tiendaropa.model.Order;
import com.tiendaropa.singleton.DiscountManager;
import com.tiendaropa.view.DiscountView;

/**
 * Controlador para manejar la logica de descuentos.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class DiscountController {
    
    private DiscountManager discountManager;
    private DiscountView discountView;
    
    /**
     * Constructor que inicializa el gestor de descuentos y la vista.
     */
    public DiscountController() {
        this.discountManager = DiscountManager.getInstance();
        this.discountView = new DiscountView();
    }
    
    /**
     * Aplica un descuento a una orden segun el tipo de descuento.
     * 
     * @param order Orden a la que se aplicara el descuento
     * @param discountType Tipo de descuento a aplicar
     */
    public void applyDiscount(Order order, int discountType) {
        double originalPrice = order.getTotalPrice();
        double discountedPrice = 0;
        String discountName = "";
        
        DiscountComponent baseDiscount = new BaseDiscount();
        
        switch (discountType) {
            case 1: // Descuento porcentual (10%)
                DiscountComponent discount1 = new PercentageDiscount(baseDiscount, 10);
                discountedPrice = discount1.applyDiscount(originalPrice);
                discountName = "Descuento porcentual (10%)";
                break;
            case 2: // Descuento porcentual (20%)
                DiscountComponent discount2 = new PercentageDiscount(baseDiscount, 20);
                discountedPrice = discount2.applyDiscount(originalPrice);
                discountName = "Descuento porcentual (20%)";
                break;
            case 3: // Descuento por categoría (15%)
                // Para el descuento por categoría, aplicamos un 15% a todos los productos
                // ya que no estamos verificando categorías específicas en esta demo
                discountedPrice = originalPrice * 0.85; // 15% de descuento
                discountName = "Descuento por categoria (15%)";
                break;
            case 4: // Descuento por cliente frecuente (12%)
                // Verificamos si el usuario es cliente frecuente
                if (order.getUser().isFrequentCustomer()) {
                    discountedPrice = originalPrice * 0.88; // 12% de descuento
                } else {
                    discountedPrice = originalPrice; // Sin descuento
                    discountName = "Descuento por cliente frecuente (12%) - No aplicado (no es cliente frecuente)";
                    break;
                }
                discountName = "Descuento por cliente frecuente (12%)";
                break;
            default:
                System.out.println("Tipo de descuento no valido.");
                return;
        }
        
        order.setTotalPrice(discountedPrice);
        
        discountView.displayDiscount(originalPrice, discountedPrice, discountName);
    }
    
    /**
     * Muestra los tipos de descuento disponibles.
     */
    public void showDiscountTypes() {
        discountView.displayDiscountTypes();
    }
    
    /**
     * Demuestra el patron Decorator con diferentes combinaciones de descuentos.
     */
    public void demonstrateDecoratorPattern() {
        System.out.println("=== DEMOSTRACION DEL PATRON DECORATOR ===");
        
        double originalPrice = 10000;
        System.out.println("Precio original: $" + String.format("%,.0f", originalPrice));
        
        // Descuento base (sin descuento)
        DiscountComponent baseDiscount = new BaseDiscount();
        double price1 = baseDiscount.applyDiscount(originalPrice);
        System.out.println("1. Descuento base: $" + String.format("%,.0f", price1));
        
        // Descuento porcentual (10%)
        DiscountComponent percentageDiscount = new PercentageDiscount(baseDiscount, 10);
        double price2 = percentageDiscount.applyDiscount(originalPrice);
        System.out.println("2. Descuento porcentual (10%): $" + String.format("%,.0f", price2));
        
        // Combinación de descuentos: porcentual (10%) + porcentual (5%)
        DiscountComponent combinedDiscount = new PercentageDiscount(percentageDiscount, 5);
        double price3 = combinedDiscount.applyDiscount(originalPrice);
        System.out.println("3. Descuento combinado (10% + 5%): $" + String.format("%,.0f", price3));
    }
}