package com.ecommerce.repository;

import com.ecommerce.model.Product;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FakeProductRepository {

    // Menggunakan ArrayList agar data bisa dimodifikasi
    private final List<Product> products;

    // Constructor dengan dependency injection
    @Autowired
    public FakeProductRepository() {
        this.products = new ArrayList<>();
        this.products.add(new Product(1, "Laptop", 6000000));
        this.products.add(new Product(2, "Mouse", 120000));
        this.products.add(new Product(3, "Keyboard", 250000));
        this.products.add(new Product(4, "Monitor", 1800000));
        this.products.add(new Product(5, "Headset", 350000));
    }

    // Mengambil semua produk
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);  // Mengembalikan salinan agar data tidak dimodifikasi langsung
    }

    // Metode untuk menambah produk baru (contoh implementasi lain)
    public void addProduct(Product product) {
        products.add(product);
    }

    // Metode untuk menghapus produk (contoh implementasi lain)
    public void removeProduct(int id) {
        products.removeIf(product -> product.getId() == id);
    }
}
