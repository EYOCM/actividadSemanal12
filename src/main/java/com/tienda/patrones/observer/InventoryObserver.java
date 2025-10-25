package com.tienda.patrones.observer;

public class InventoryObserver implements Observer {
    @Override
    public void update() {
        System.out.println(">> Alerta: ¡Hay productos con stock agotado!");
    }
}
