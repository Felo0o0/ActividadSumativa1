/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.model;

/**
 * Clase que representa un usuario en el sistema de la tienda de ropa.
 * 
 * Nota: Esta clase mantiene propiedades como id, email y frequentCustomer
 * por las siguientes razones:
 * 
 * 1. Coherencia con el modelo de dominio: En un sistema real de tienda online,
 *    los usuarios tienen identificadores, correos electronicos y estados como
 *    "cliente frecuente".
 * 
 * 2. Demostracion del patron Decorator: La propiedad frequentCustomer se utiliza
 *    en el decorador FrequentCustomerDiscount, lo que demuestra como los
 *    decoradores pueden usar informacion contextual.
 * 
 * 3. Extensibilidad: Si en el futuro se expandiera el sistema, ya se tendria
 *    la estructura basica para manejar diferentes tipos de usuarios.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class User {
    private int id;
    private String name;
    private String email;
    private boolean frequentCustomer;
    
    /**
     * Constructor para crear un nuevo usuario.
     * 
     * @param id Identificador unico del usuario
     * @param name Nombre del usuario
     * @param email Correo electronico del usuario
     * @param frequentCustomer Indica si es un cliente frecuente
     */
    public User(int id, String name, String email, boolean frequentCustomer) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.frequentCustomer = frequentCustomer;
    }
    
    // Getters y setters
    
    /**
     * Obtiene el identificador del usuario.
     * 
     * @return Identificador del usuario
     */
    public int getId() {
        return id;
    }
    
    /**
     * Obtiene el nombre del usuario.
     * 
     * @return Nombre del usuario
     */
    public String getName() {
        return name;
    }
    
    /**
     * Obtiene el correo electronico del usuario.
     * 
     * @return Correo electronico del usuario
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Verifica si el usuario es un cliente frecuente.
     * 
     * @return true si es cliente frecuente, false en caso contrario
     */
    public boolean isFrequentCustomer() {
        return frequentCustomer;
    }
    
    /**
     * Establece si el usuario es un cliente frecuente.
     * 
     * @param frequentCustomer Estado de cliente frecuente
     */
    public void setFrequentCustomer(boolean frequentCustomer) {
        this.frequentCustomer = frequentCustomer;
    }
    
    /**
     * Devuelve una representacion en texto del usuario.
     * 
     * @return Representacion en texto del usuario
     */
    @Override
    public String toString() {
        return "Usuario: " + name + " (ID: " + id + "), Email: " + email + 
               ", Cliente frecuente: " + (frequentCustomer ? "Si" : "No");
    }
}