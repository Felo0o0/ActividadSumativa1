/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.controller;

import java.util.ArrayList;
import java.util.List;
import com.tiendaropa.model.Product;
import com.tiendaropa.view.ProductView;

/**
 * Controlador para manejar la logica de productos.
 * 
 * @author Equipo TiendaRopa
 * @version 1.0
 */
public class ProductController {
    
    private List<Product> products;
    private ProductView productView;
    
    /**
     * Constructor que inicializa la lista de productos y la vista.
     */
    public ProductController() {
        this.products = new ArrayList<>();
        this.productView = new ProductView();
        initializeProducts(); // Inicializa algunos productos de ejemplo
    }
    
    /**
     * Inicializa algunos productos de ejemplo.
     */
    private void initializeProducts() {
        products.add(new Product(1, "Camiseta Basica", "Camisetas", 9990));
        products.add(new Product(2, "Pantalon Jeans", "Pantalones", 19990));
        products.add(new Product(3, "Chaqueta de Cuero", "Chaquetas", 59990));
        products.add(new Product(4, "Vestido Elegante", "Vestidos", 29990));
        products.add(new Product(5, "Zapatos Deportivos", "Calzado", 39990));
    }
    
    /**
     * Obtiene la lista de productos.
     * 
     * @return Lista de productos
     */
    public List<Product> getProducts() {
        return products;
    }
    
    /**
     * Obtiene un producto por su ID.
     * 
     * @param id ID del producto
     * @return Producto encontrado o null si no existe
     */
    public Product getProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
    
    /**
     * Muestra todos los productos disponibles.
     */
    public void showAllProducts() {
        productView.displayProducts(products);
    }
    
    /**
     * Muestra los detalles de un producto especifico.
     * 
     * @param id ID del producto a mostrar
     */
    public void showProductDetails(int id) {
        Product product = getProductById(id);
        if (product != null) {
            productView.displayProduct(product);
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}