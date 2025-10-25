package com.tienda.patrones.model;

import com.tienda.patrones.observer.Observer;
import com.tienda.patrones.observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class Cart implements Subject {
    private final List<Product> items = new ArrayList<>();
    private final List<Observer> observers = new ArrayList<>();

    public void add(Product p) {
        items.add(p);
        notifyObservers();
    }

    public Product removeAt(int index) {
        if (index < 0 || index >= items.size()) return null;
        Product removed = items.remove(index);
        notifyObservers();
        return removed;
    }

    public List<Product> getItems() { return items; }

    public double getTotal() {
        return items.stream().mapToDouble(Product::getCost).sum();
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
