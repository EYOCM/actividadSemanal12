package com.tienda.patrones.facade;

import com.tienda.patrones.model.Cart;
import com.tienda.patrones.model.Product;
import com.tienda.patrones.singleton.AppConfig;
import com.tienda.patrones.util.SimpleLogger;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CheckoutFacade {
    private final Cart cart;
    private final AppConfig config = AppConfig.getInstance();

    public CheckoutFacade(Cart cart) { this.cart = cart; }

    public void checkout() {
        reviewCart();
        applyTaxes();
        chargePayment();
        String orderId = generateOrder();
        sendReceipt(orderId);
        SimpleLogger.info("Compra completada. Orden: " + orderId);
    }

    public void reviewCart() {
        System.out.println("===== Resumen del Carrito =====");
        int i = 1;
        for (Product p : cart.getItems()) {
            System.out.printf("%d) %s - %.2f%s%n", i++, p.getDescription(), p.getCost(), config.getMoneda());
        }
        System.out.printf("Subtotal: %.2f%s%n", cart.getTotal(), config.getMoneda());
    }

    private void applyTaxes() {
        double tax = cart.getTotal() * config.getImpuesto();
        System.out.printf("Impuestos (%.0f%%): %.2f%s%n", config.getImpuesto()*100, tax, config.getMoneda());
        System.out.printf("Total a pagar: %.2f%s%n", (cart.getTotal()+tax), config.getMoneda());
    }

    private void chargePayment() {
        System.out.println("Cobrando pago... [SIMULADO]");
    }

    private String generateOrder() {
        String orderId = "ORD-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        System.out.println("Generando orden: " + orderId);
        return orderId;
    }

    private void sendReceipt(String orderId) {
        String dir = config.getRutaRecibos();
        new File(dir).mkdirs();
        File out = new File(dir, orderId + ".txt");
        try (FileWriter fw = new FileWriter(out)) {
            fw.write("Recibo: " + orderId + "\n");
            fw.write("Detalles:\n");
            for (Product p : cart.getItems()) {
                fw.write("- " + p.getDescription() + " : " + String.format("%.2f", p.getCost()) + config.getMoneda() + "\n");
            }
            double subtotal = cart.getTotal();
            double tax = subtotal * config.getImpuesto();
            fw.write("Subtotal: " + String.format("%.2f", subtotal) + config.getMoneda() + "\n");
            fw.write("Impuesto (" + (int)(config.getImpuesto()*100) + "%): " + String.format("%.2f", tax) + config.getMoneda() + "\n");
            fw.write("Total: " + String.format("%.2f", subtotal + tax) + config.getMoneda() + "\n");
        } catch (IOException e) {
            System.err.println("Error al escribir el recibo: " + e.getMessage());
        }
        System.out.println("Recibo guardado en: " + out.getAbsolutePath());
    }
}
