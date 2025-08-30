/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.singleton;

import com.tiendaropa.decorator.DiscountComponent;

/**
 * Implementacion del patron Singleton para la gestion de descuentos.
 * Esta clase es responsable de aplicar diferentes tipos de descuentos
 * a los productos de la tienda de ropa online.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class DiscountManager {
    
    // Instancia única (privada, estática y final)
    private static final DiscountManager instance = new DiscountManager();
    
    /**
     * Constructor privado para evitar la instanciacion directa de la clase.
     * Parte esencial del patron Singleton.
     */
    private DiscountManager() {
        // Inicialización de recursos si es necesario
        System.out.println("DiscountManager inicializado.");
    }
    
    /**
     * Metodo estatico que proporciona el punto de acceso global a la instancia unica.
     * 
     * @return La instancia unica de DiscountManager
     */
    public static DiscountManager getInstance() {
        return instance;
    }
    
    /**
     * Aplica un descuento al precio proporcionado segun el tipo de descuento.
     * 
     * @param price Precio original del producto
     * @param discountType Tipo de descuento a aplicar
     * @return El precio con el descuento aplicado
     */
    public double applyDiscount(double price, String discountType) {
        switch (discountType) {
            case "PERCENTAGE_10":
                return price * 0.9; // 10% de descuento
            case "PERCENTAGE_20":
                return price * 0.8; // 20% de descuento
            case "CATEGORY":
                return price * 0.85; // 15% de descuento por categoría
            case "FREQUENT_CUSTOMER":
                return price * 0.88; // 12% de descuento para clientes frecuentes
            default:
                return price; // Sin descuento
        }
    }
    
    /**
     * Aplica un componente de descuento a un precio.
     * Este metodo se utiliza con el patron Decorator.
     * 
     * @param price Precio original
     * @param discount Componente de descuento a aplicar
     * @return Precio con descuento aplicado
     */
    public double applyDiscount(double price, DiscountComponent discount) {
        return discount.applyDiscount(price);
    }
}