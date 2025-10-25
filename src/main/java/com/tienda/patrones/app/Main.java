package com.tienda.patrones.app;

import com.tienda.patrones.decorator.DiscountDecorator;
import com.tienda.patrones.decorator.GiftWrapDecorator;
import com.tienda.patrones.decorator.WarrantyDecorator;
import com.tienda.patrones.facade.CheckoutFacade;
import com.tienda.patrones.model.*;
import com.tienda.patrones.observer.InventoryObserver;
import com.tienda.patrones.observer.TotalObserver;
import com.tienda.patrones.singleton.AppConfig;
import com.tienda.patrones.util.SimpleLogger;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        config.setMoneda("Q");
        config.setImpuesto(0.12);
        config.setRutaRecibos("receipts");

        Inventory inventory = new Inventory();
        inventory.addObserver(new InventoryObserver());

        // Productos iniciales
        BasicProduct laptop = new BasicProduct("SKU1", "Laptop", 6000, 2);
        BasicProduct mouse = new BasicProduct("SKU2", "Mouse", 150, 5);
        BasicProduct teclado = new BasicProduct("SKU3", "Teclado", 225, 3);
        inventory.addProduct(laptop);
        inventory.addProduct(mouse);
        inventory.addProduct(teclado);

        Cart cart = new Cart();
        cart.addObserver(new TotalObserver(cart));

        Scanner sc = new Scanner(System.in);
        int option;
        do {
            System.out.println("\n=== TIENDA (Consola) ===");
            System.out.println("1. Listar productos");
            System.out.println("2. Agregar producto al carrito");
            System.out.println("3. Eliminar producto del carrito");
            System.out.println("4. Aplicar decorador a un producto del carrito");
            System.out.println("5. Mostrar carrito");
            System.out.println("6. Checkout (Fachada)");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            while (!sc.hasNextInt()) { System.out.print("Ingrese número válido: "); sc.next(); }
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> listProducts(inventory);
                case 2 -> addToCart(sc, inventory, cart);
                case 3 -> removeFromCart(sc, inventory, cart);
                case 4 -> decorateItem(sc, cart);
                case 5 -> showCart(cart);
                case 6 -> new CheckoutFacade(cart).checkout();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (option != 0);

        sc.close();
    }

    private static void listProducts(Inventory inventory) {
        System.out.println("=== Productos disponibles ===");
        for (BasicProduct p : inventory.getProducts()) {
            System.out.printf("%s) %s - Q%.2f (stock: %d)%n", p.getSku(), p.getDescription(), p.getCost(), p.getStock());
        }
    }

    private static void addToCart(Scanner sc, Inventory inventory, Cart cart) {
        listProducts(inventory);
        System.out.print("Ingrese SKU del producto a agregar: ");
        String sku = sc.nextLine().trim();
        BasicProduct base = inventory.findBySku(sku);
        if (base == null) {
            System.out.println("SKU no encontrado.");
            return;
        }
        if (base.getStock() <= 0) {
            System.out.println("Sin stock para este producto.");
            return;
        }
        // Agrega la versión básica al carrito y reduce stock
        cart.add(base);
        inventory.reduceStock(base.getSku(), 1);
        SimpleLogger.info("Producto agregado al carrito: " + base.getDescription());
    }

    private static void removeFromCart(Scanner sc, Inventory inventory, Cart cart) {
        showCart(cart);
        System.out.print("Índice a eliminar (1..n): ");
        if (!sc.hasNextInt()) { System.out.println("Índice inválido."); sc.nextLine(); return; }
        int idx = sc.nextInt(); sc.nextLine();
        Product removed = cart.removeAt(idx - 1);
        if (removed == null) {
            System.out.println("No se pudo eliminar.");
            return;
        }
        // Si el producto original es BasicProduct, regresamos stock
        if (removed instanceof BasicProduct bp) {
            inventory.increaseStock(bp.getSku(), 1);
        }
        System.out.println("Eliminado: " + removed.getDescription());
    }

    private static void decorateItem(Scanner sc, Cart cart) {
        showCart(cart);
        System.out.print("Índice a decorar (1..n): ");
        if (!sc.hasNextInt()) { System.out.println("Índice inválido."); sc.nextLine(); return; }
        int idx = sc.nextInt(); sc.nextLine();
        int realIndex = idx - 1;
        List<Product> items = cart.getItems();
        if (realIndex < 0 || realIndex >= items.size()) {
            System.out.println("Índice fuera de rango.");
            return;
        }
        Product selected = items.get(realIndex);
        System.out.println("Elegir decorador:");
        System.out.println("1) Envoltura (+Q5.00)");
        System.out.println("2) Garantía (+10%)");
        System.out.println("3) Descuento (porcentaje)");
        System.out.print("Opción: ");
        if (!sc.hasNextInt()) { System.out.println("Opción inválida."); sc.nextLine(); return; }
        int d = sc.nextInt(); sc.nextLine();

        Product decorated = selected;
        switch (d) {
            case 1 -> decorated = new GiftWrapDecorator(selected);
            case 2 -> decorated = new WarrantyDecorator(selected);
            case 3 -> {
                System.out.print("Ingrese porcentaje de descuento (ej. 15 para 15%): ");
                while (!sc.hasNextDouble()) { System.out.print("Número válido: "); sc.next(); }
                double pct = sc.nextDouble(); sc.nextLine();
                decorated = new DiscountDecorator(selected, pct / 100.0);
            }
            default -> { System.out.println("Opción inválida."); return; }
        }
        items.set(realIndex, decorated);
        System.out.println("Decorador aplicado: " + decorated.getDescription());
        // Notificar manualmente cambio en total
        cart.notifyObservers();
    }

    private static void showCart(Cart cart) {
        System.out.println("=== Carrito ===");
        int i = 1;
        for (Product p : cart.getItems()) {
            System.out.printf("%d) %s - Q%.2f%n", i++, p.getDescription(), p.getCost());
        }
        System.out.printf("Total: Q%.2f%n", cart.getTotal());
    }
}
