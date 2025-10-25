package com.tienda.patrones.decorator;

import com.tienda.patrones.model.Product;

public abstract class ProductDecorator implements Product {
    protected final Product product;

    protected ProductDecorator(Product product) { this.product = product; }

    @Override
    public String getSku() { return product.getSku(); }
}
