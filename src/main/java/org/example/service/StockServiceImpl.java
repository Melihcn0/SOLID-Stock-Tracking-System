package org.example.service;

import org.example.model.Stock;
import org.example.repository.StockRepository;

import java.util.List;

public class StockServiceImpl implements StockService {

    private final StockRepository repo;

    public StockServiceImpl(StockRepository repo) {
        this.repo = repo;
    }

    @Override
    public void addProduct(String name) {
        repo.create(new Stock(name));
        System.out.println("Ürün eklendi!");
    }

    @Override
    public void increaseStock(int id, int amount) {
        repo.increase(id, amount);
        System.out.println("Stok artırıldı!");
    }

    @Override
    public void reduceStock(int id, int amount) {
        if (repo.reduce(id, amount))
            System.out.println("Stok azaltıldı!");
        else
            System.out.println("Yeterli stok yok!");
    }

    @Override
    public void listStock() {
        List<Stock> list = repo.getAll();

        if (list.isEmpty()) {
            System.out.println("Stok listesi boş. Kayıt bulunamadı.");
            return;
        }

        System.out.println("------------------------- Mevcut Stok Durumu ---------------------------------");
        System.out.println("        ID      |       İsim      |         Miktar        |         Durum     ");
        System.out.println("----------------|-----------------|-----------------------|-------------------");

        list.forEach(s -> {
            int amount = s.getAmount();

            if (amount >= 0) {
                String status;

                if (amount <= 25) {
                    status = "[||||            ] Stok Tükenmek Üzere";
                } else if (amount <= 50) {
                    status = "[||||||||        ] Stok Kritik";
                } else if (amount <= 75) {
                    status = "[||||||||||||    ] Stok Orta";
                } else if (amount <= 100) {
                    status = "[||||||||||||||||] Stok Var";
                }
                else {
                    status = "Stok Tükendi";
                }

                System.out.println(s.getId() + " | " + s.getName() + " | " + amount + " | " + status);
            }
        });

        System.out.println("------------------------------------------------------------------------------");
    }
}
