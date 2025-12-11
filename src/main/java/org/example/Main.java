package org.example;
import org.example.repository.StockRepositoryImpl;
import org.example.service.StockService;
import org.example.service.StockServiceImpl;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StockService service = new StockServiceImpl(new StockRepositoryImpl());
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- STOK CRUD MENÜ ---");
            System.out.println("1 - Ürün Ekle");
            System.out.println("2 - Stok Arttır");
            System.out.println("3 - Stok Azalt");
            System.out.println("4 - Stok Listele");
            System.out.println("0 - Çıkış");
            System.out.print("Seçim: ");

            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1 -> {
                    System.out.print("Ürün Adı: ");
                    service.addProduct(scanner.nextLine());
                }
                case 2 -> {
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    System.out.print("Artış miktarı: ");
                    service.increaseStock(id, scanner.nextInt());
                }
                case 3 -> {
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    System.out.print("Azaltılacak miktar: ");
                    service.reduceStock(id, scanner.nextInt());
                }
                case 4 -> service.listStock();
                case 0 -> { return; }
                default -> System.out.println("Geçersiz seçim!");
            }
        }
    }
}
