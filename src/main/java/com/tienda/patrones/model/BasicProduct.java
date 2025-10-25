package com.tienda.patrones.model;

public class BasicProduct implements Product {
    private final String sku;
    private final String name;
    private final double price;
    private int stock;

    public BasicProduct(String sku, String name, double price, int stock) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    @Override
    public String getDescription() { return name; }

    @Override
    public double getCost() { return price; }

    @Override
    public String getSku() { return sku; }

    public int getStock() { return stock; }
    public void reduceStock(int qty) { this.stock = Math.max(0, this.stock - qty); }
    public void increaseStock(int qty) { this.stock += qty; }
}
