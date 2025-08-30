/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.main;

import java.util.Scanner;
import com.tiendaropa.controller.CartController;
import com.tiendaropa.controller.DiscountController;
import com.tiendaropa.controller.ProductController;
import com.tiendaropa.model.Order;
import com.tiendaropa.model.Product;
import com.tiendaropa.model.User;
import com.tiendaropa.service.OrderService;
import com.tiendaropa.singleton.DiscountManager;

/**
 * Clase principal que inicia la aplicacion.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class Main {
    
    private static Scanner scanner = new Scanner(System.in);
    private static ProductController productController = new ProductController();
    private static CartController cartController = new CartController();
    private static DiscountController discountController = new DiscountController();
    private static OrderService orderService = new OrderService();
    private static User currentUser;
    
    /**
     * Metodo principal que inicia la aplicacion.
     * 
     * @param args Argumentos de linea de comandos
     */
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PEDIDOS ONLINE - TIENDA DE ROPA ===");
        
        // Crear un usuario de ejemplo
        currentUser = new User(1, "Juan Perez", "juan@example.com", true);
        System.out.println("Usuario actual: " + currentUser.getName());
        
        int option;
        do {
            showMenu();
            option = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea
            
            processOption(option);
            
        } while (option != 0);
        
        System.out.println("Gracias por usar el sistema. ¡Hasta pronto!");
        scanner.close();
    }
    
    /**
     * Muestra el menu principal.
     */
    private static void showMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Crear orden estandar");
        System.out.println("2. Crear orden express");
        System.out.println("3. Crear orden pickup");
        System.out.println("4. Mostrar todas las ordenes");
        System.out.println("5. Aplicar descuento a una orden");
        System.out.println("6. Demostrar patron Singleton (DiscountManager)");
        System.out.println("7. Demostrar patron Decorator (Descuentos)");
        System.out.println("8. Demostrar patron Command (Acciones de carrito)");
        System.out.println("9. Demostrar patron Factory (Creacion de ordenes)");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }
    
    /**
     * Procesa la opcion seleccionada por el usuario.
     * 
     * @param option Opcion seleccionada
     */
    private static void processOption(int option) {
        switch (option) {
            case 1:
                createStandardOrder();
                break;
            case 2:
                createExpressOrder();
                break;
            case 3:
                createPickupOrder();
                break;
            case 4:
                showAllOrders();
                break;
            case 5:
                applyDiscountToOrder();
                break;
            case 6:
                demonstrateSingletonPattern();
                break;
            case 7:
                demonstrateDecoratorPattern();
                break;
            case 8:
                demonstrateCommandPattern();
                break;
            case 9:
                demonstrateFactoryPattern();
                break;
            case 0:
                System.out.println("Saliendo del sistema...");
                break;
            default:
                System.out.println("Opcion no valida. Intente de nuevo.");
        }
    }
    
    /**
     * Crea una orden estandar y agrega productos a ella.
     */
    private static void createStandardOrder() {
        Order order = orderService.createStandardOrder(currentUser);
        cartController.addOrder(order);
        addProductsToOrder(order);
    }
    
    /**
     * Crea una orden express y agrega productos a ella.
     */
    private static void createExpressOrder() {
        Order order = orderService.createExpressOrder(currentUser);
        cartController.addOrder(order);
        addProductsToOrder(order);
    }
    
    /**
     * Crea una orden de recogida y agrega productos a ella.
     */
    private static void createPickupOrder() {
        Order order = orderService.createPickupOrder(currentUser);
        cartController.addOrder(order);
        addProductsToOrder(order);
    }
    
    /**
     * Agrega productos a una orden.
     * 
     * @param order Orden a la que se agregaran productos
     */
    private static void addProductsToOrder(Order order) {
        System.out.println("\nAgregar productos a la orden #" + order.getId());
        productController.showAllProducts();
        
        boolean addMore = true;
        while (addMore) {
            System.out.print("\nSeleccione un producto (1-" + productController.getProducts().size() + ") o 0 para terminar: ");
            int productIndex = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea
            
            if (productIndex == 0) {
                addMore = false;
            } else if (productIndex > 0 && productIndex <= productController.getProducts().size()) {
                Product product = productController.getProducts().get(productIndex - 1);
                cartController.addProductToOrder(order, product);
            } else {
                System.out.println("Producto no valido. Intente de nuevo.");
            }
        }
    }
    
    /**
     * Muestra todas las ordenes.
     */
    private static void showAllOrders() {
        cartController.showAllOrders();
    }
    
    /**
     * Aplica un descuento a una orden seleccionada.
     */
    private static void applyDiscountToOrder() {
        if (cartController.getOrders().isEmpty()) {
            System.out.println("No hay ordenes disponibles para aplicar descuentos.");
            return;
        }
        
        cartController.showAllOrders();
        
        System.out.print("\nSeleccione una orden por su ID: ");
        int orderId = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea
        
        Order order = cartController.getOrderById(orderId);
        if (order == null) {
            System.out.println("Orden no encontrada.");
            return;
        }
        
        discountController.showDiscountTypes();
        
        System.out.print("\nSeleccione un tipo de descuento (1-4): ");
        int discountType = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea
        
        discountController.applyDiscount(order, discountType);
    }
    
    /**
     * Demuestra el patron Singleton con DiscountManager.
     */
    private static void demonstrateSingletonPattern() {
        System.out.println("=== DEMOSTRACION DEL PATRON SINGLETON ===");
        
        System.out.println("1. Obteniendo primera instancia de DiscountManager:");
        DiscountManager manager1 = DiscountManager.getInstance();
        System.out.println("   Instancia 1: " + manager1);
        
        System.out.println("\n2. Obteniendo segunda instancia de DiscountManager:");
        DiscountManager manager2 = DiscountManager.getInstance();
        System.out.println("   Instancia 2: " + manager2);
        
        System.out.println("\n3. Verificando si ambas instancias son la misma:");
        System.out.println("   ¿Son la misma instancia? " + (manager1 == manager2 ? "Si" : "No"));
        
        System.out.println("\nEl patron Singleton garantiza que solo exista una instancia de DiscountManager");
        System.out.println("en toda la aplicacion, lo que permite centralizar la gestion de descuentos.");
    }
    
    /**
     * Demuestra el patron Decorator con diferentes tipos de descuentos.
     */
    private static void demonstrateDecoratorPattern() {
        discountController.demonstrateDecoratorPattern();
    }
    
    /**
     * Demuestra el patron Command con acciones de carrito.
     */
    private static void demonstrateCommandPattern() {
        System.out.println("=== DEMOSTRACION DEL PATRON COMMAND ===");
        
        if (cartController.getOrders().isEmpty()) {
            System.out.println("Primero debe crear una orden para demostrar el patron Command.");
            return;
        }
        
        Order order = cartController.getOrders().get(0);
        System.out.println("Usando la orden #" + order.getId() + " para la demostracion.");
        
        System.out.println("\n1. Estado inicial del carrito:");
        cartController.showOrderDetails(order.getId());
        
        System.out.println("\n2. Ejecutando comando AddToCartCommand:");
        Product product = productController.getProducts().get(0);
        cartController.addProductToOrder(order, product);
        
        System.out.println("\n3. Ejecutando comando RemoveFromCartCommand:");
        cartController.removeProductFromOrder(order, product);
        
        System.out.println("\nEl patron Command encapsula una solicitud como un objeto,");
        System.out.println("permitiendo parametrizar clientes con diferentes solicitudes,");
        System.out.println("hacer cola o registrar solicitudes, y admitir operaciones reversibles.");
    }
    
    /**
     * Demuestra el patron Factory con diferentes tipos de ordenes.
     */
    private static void demonstrateFactoryPattern() {
        orderService.demonstrateFactoryPattern(currentUser);
    }
}