package com.tienda.patrones.decorator;

import com.tienda.patrones.model.Product;

public class DiscountDecorator extends ProductDecorator {
    private final double discount; // 0.20 => 20%

    public DiscountDecorator(Product product, double discount) {
        super(product);
        this.discount = discount;
    }

    @Override
    public String getDescription() {
        int pct = (int)Math.round(discount * 100);
        return product.getDescription() + " - Descuento (" + pct + "%)";
    }

    @Override
    public double getCost() { return product.getCost() * (1 - discount); }
}
