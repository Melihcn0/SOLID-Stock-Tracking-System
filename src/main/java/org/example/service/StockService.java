package org.example.service;

public interface StockService {
    void addProduct(String name);
    void increaseStock(int id, int amount);
    void reduceStock(int id, int amount);
    void listStock();
}
