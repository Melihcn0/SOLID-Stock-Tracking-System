package org.example.model;

public class Stock {
    private int id;
    private String name;
    private int amount;

    public Stock() {}

    public Stock(String name) {
        this.name = name;
        this.amount = 0;
    }
    public Stock(int id, String name, int amount) {
        this.id = id;
        this.name = name;
        this.amount = amount;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }
}
