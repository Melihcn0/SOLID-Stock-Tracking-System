package org.example.repository;

import org.example.db.Database;
import org.example.model.Stock;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StockRepositoryImpl implements StockRepository {

    @Override
    public void create(Stock stock) {
        String sql = "INSERT INTO stock (name, amount) VALUES (?, 0)";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, stock.getName());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void increase(int id, int amount) {
        String sql = "UPDATE stock SET amount = amount + ? WHERE id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, amount);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean reduce(int id, int amount) {
        String sql = "UPDATE stock SET amount = amount - ? WHERE id = ? AND amount - ? >= 0";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, amount);
            ps.setInt(2, id);
            ps.setInt(3, amount);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Stock> getAll() {
        List<Stock> list = new ArrayList<>();
        String sql = "SELECT id, name, SUM(amount) AS total_amount FROM stock GROUP BY id,name";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Stock(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("total_amount")
                ));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

}
