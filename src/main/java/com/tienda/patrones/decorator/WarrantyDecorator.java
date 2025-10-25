package com.tienda.patrones.decorator;

import com.tienda.patrones.model.Product;

public class WarrantyDecorator extends ProductDecorator {
    public WarrantyDecorator(Product product) { super(product); }

    @Override
    public String getDescription() { return product.getDescription() + " + Garantía extendida (10%)"; }

    @Override
    public double getCost() { return product.getCost() * 1.10; }
}
