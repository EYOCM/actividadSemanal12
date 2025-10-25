package com.tienda.patrones.decorator;

import com.tienda.patrones.model.Product;

public class GiftWrapDecorator extends ProductDecorator {
    public GiftWrapDecorator(Product product) { super(product); }

    @Override
    public String getDescription() { return product.getDescription() + " + Envoltura de regalo"; }

    @Override
    public double getCost() { return product.getCost() + 5.00; }
}
