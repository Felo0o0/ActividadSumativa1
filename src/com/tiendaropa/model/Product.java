/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.model;

/**
 * Clase que representa un producto en la tienda de ropa.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    
    /**
     * Constructor para crear un nuevo producto.
     * 
     * @param id Identificador unico del producto
     * @param name Nombre del producto
     * @param category Categoria a la que pertenece el producto
     * @param price Precio del producto
     */
    public Product(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }
    
    // Getters y setters
    
    /**
     * Obtiene el identificador del producto.
     * 
     * @return Identificador del producto
     */
    public int getId() {
        return id;
    }
    
    /**
     * Obtiene el nombre del producto.
     * 
     * @return Nombre del producto
     */
    public String getName() {
        return name;
    }
    
    /**
     * Obtiene la categoria del producto.
     * 
     * @return Categoria del producto
     */
    public String getCategory() {
        return category;
    }
    
    /**
     * Obtiene el precio del producto.
     * 
     * @return Precio del producto
     */
    public double getPrice() {
        return price;
    }
    
    /**
     * Establece el precio del producto.
     * 
     * @param price Nuevo precio del producto
     */
    public void setPrice(double price) {
        this.price = price;
    }
    
    /**
     * Devuelve una representacion en texto del producto.
     * 
     * @return Representacion en texto del producto
     */
    @Override
    public String toString() {
        return "Producto: " + name + " (ID: " + id + "), Categoria: " + category + ", Precio: $" + String.format("%,.0f", price);
    }
}