package org.example.repository;
import org.example.model.Stock;
import java.util.List;

public interface StockRepository {
    void create(Stock stock);
    void increase(int id, int amount);
    boolean reduce(int id, int amount);
    List<Stock> getAll();
}
