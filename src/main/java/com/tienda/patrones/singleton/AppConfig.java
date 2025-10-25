package com.tienda.patrones.singleton;

public class AppConfig {
    private static AppConfig instance;
    private String moneda = "Q";
    private double impuesto = 0.12; // 12%
    private String rutaRecibos = "receipts";

    private AppConfig() {}

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    // Getters y Setters
    public String getMoneda() { return moneda; }
    public void setMoneda(String moneda) { this.moneda = moneda; }

    public double getImpuesto() { return impuesto; }
    public void setImpuesto(double impuesto) { this.impuesto = impuesto; }

    public String getRutaRecibos() { return rutaRecibos; }
    public void setRutaRecibos(String rutaRecibos) { this.rutaRecibos = rutaRecibos; }
}
