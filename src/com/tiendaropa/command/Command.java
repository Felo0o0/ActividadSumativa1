/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.command;

/**
 * Interfaz Command para el patron Command.
 * Define el metodo comun para todos los comandos.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public interface Command {
    
    /**
     * Ejecuta el comando.
     */
    void execute();
}