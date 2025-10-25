package com.tienda.patrones.model;

import com.tienda.patrones.observer.Observer;
import com.tienda.patrones.observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class Inventory implements Subject {
    private final List<BasicProduct> products = new ArrayList<>();
    private final List<Observer> observers = new ArrayList<>();

    public void addProduct(BasicProduct p) { products.add(p); }
    public List<BasicProduct> getProducts() { return products; }

    public BasicProduct findBySku(String sku) {
        for (BasicProduct p : products) {
            if (p.getSku().equalsIgnoreCase(sku)) return p;
        }
        return null;
    }

    public void reduceStock(String sku, int qty) {
        BasicProduct p = findBySku(sku);
        if (p != null) {
            int before = p.getStock();
            p.reduceStock(qty);
            if (before > 0 && p.getStock() == 0) {
                notifyObservers();
            }
        }
    }

    public void increaseStock(String sku, int qty) {
        BasicProduct p = findBySku(sku);
        if (p != null) {
            p.increaseStock(qty);
        }
    }

    @Override
    public void addObserver(Observer o) { observers.add(o); }

    @Override
    public void removeObserver(Observer o) { observers.remove(o); }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) o.update();
    }
}
