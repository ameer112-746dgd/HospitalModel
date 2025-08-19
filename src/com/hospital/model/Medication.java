package com.hospital.model;

public class Medication {
    private String name;
    private int stock;

    public Medication(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public int getStock() {
        return stock;
    }

    public boolean reduceStock() {
        if (stock > 0) {
            stock--;
            return true;
        }
        return false;
    }
}
