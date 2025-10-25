package com.tienda.patrones.observer;

import com.tienda.patrones.model.Cart;

public class TotalObserver implements Observer {
    private final Cart cart;

    public TotalObserver(Cart cart) { this.cart = cart; }

    @Override
    public void update() {
        System.out.println(">> Nuevo total del carrito: " + String.format("Q%.2f", cart.getTotal()));
    }
}
