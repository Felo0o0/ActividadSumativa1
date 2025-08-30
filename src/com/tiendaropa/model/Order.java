/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Clase que representa una orden de compra en la tienda de ropa.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class Order {
    private int id;
    private User user;
    private List<Product> products;
    private String orderType;
    private String status;
    private double totalPrice;
    
    /**
     * Constructor para crear una nueva orden.
     * 
     * @param user Usuario que realiza la orden
     * @param orderType Tipo de orden (estandar, express, pickup)
     */
    public Order(User user, String orderType) {
        this.id = generateRandomId();
        this.user = user;
        this.products = new ArrayList<>();
        this.orderType = orderType;
        this.status = "Pendiente";
        this.totalPrice = 0.0;
    }
    
    /**
     * Genera un ID aleatorio entre 1 y 999.
     * 
     * @return ID aleatorio
     */
    private int generateRandomId() {
        Random random = new Random();
        return random.nextInt(999) + 1;
    }
    
    /**
     * Agrega un producto a la orden.
     * 
     * @param product Producto a agregar
     */
    public void addProduct(Product product) {
        products.add(product);
        calculateTotalPrice();
    }
    
    /**
     * Elimina un producto de la orden.
     * 
     * @param product Producto a eliminar
     * @return true si se elimino correctamente, false en caso contrario
     */
    public boolean removeProduct(Product product) {
        boolean removed = products.remove(product);
        if (removed) {
            calculateTotalPrice();
        }
        return removed;
    }
    
    /**
     * Calcula el precio total de la orden.
     */
    private void calculateTotalPrice() {
        totalPrice = 0.0;
        for (Product product : products) {
            totalPrice += product.getPrice();
        }
    }
    
    /**
     * Obtiene el identificador de la orden.
     * 
     * @return Identificador de la orden
     */
    public int getId() {
        return id;
    }
    
    /**
     * Obtiene el usuario que realizo la orden.
     * 
     * @return Usuario que realizo la orden
     */
    public User getUser() {
        return user;
    }
    
    /**
     * Obtiene la lista de productos de la orden.
     * 
     * @return Lista de productos
     */
    public List<Product> getProducts() {
        return products;
    }
    
    /**
     * Obtiene el tipo de orden.
     * 
     * @return Tipo de orden
     */
    public String getOrderType() {
        return orderType;
    }
    
    /**
     * Obtiene el estado actual de la orden.
     * 
     * @return Estado de la orden
     */
    public String getStatus() {
        return status;
    }
    
    /**
     * Establece el estado de la orden.
     * 
     * @param status Nuevo estado de la orden
     */
    public void setStatus(String status) {
        this.status = status;
    }
    
    /**
     * Obtiene el precio total de la orden.
     * 
     * @return Precio total
     */
    public double getTotalPrice() {
        return totalPrice;
    }
    
    /**
     * Establece el precio total de la orden.
     * 
     * @param totalPrice Nuevo precio total
     */
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
    
    /**
     * Devuelve una representacion en texto de la orden.
     * 
     * @return Representacion en texto de la orden
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Orden #").append(id).append(" (").append(orderType).append(")\n");
        sb.append("Cliente: ").append(user.getName()).append("\n");
        sb.append("Estado: ").append(status).append("\n");
        sb.append("Productos:\n");
        
        for (Product product : products) {
            sb.append("- ").append(product.getName())
              .append(" ($").append(String.format("%,.0f", product.getPrice())).append(")\n");
        }
        
        sb.append("Precio Total: $").append(String.format("%,.0f", totalPrice));
        return sb.toString();
    }
}