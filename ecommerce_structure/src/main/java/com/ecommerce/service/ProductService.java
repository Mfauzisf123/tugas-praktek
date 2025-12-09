package com.ecommerce.repository;

import com.ecommerce.model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

@Repository
public class FakeProductRepository {

    // Menyimpan data produk di ArrayList (bisa dimodifikasi)
    private final List<Product> products;

    // Constructor
    public FakeProductRepository() {
        this.products = new ArrayList<>();
        // Menambahkan beberapa produk untuk testing
        products.add(new Product(1, "Laptop", 6000000));
        products.add(new Product(2, "Mouse", 120000));
        products.add(new Product(3, "Keyboard", 250000));
        products.add(new Product(4, "Monitor", 1800000));
        products.add(new Product(5, "Headset", 350000));
    }

    // Mengambil semua produk. Mengembalikan salinan daftar produk agar tidak bisa dimodifikasi langsung.
    public List<Product> getAllProducts() {
        return Collections.unmodifiableList(products);  // Mengembalikan list yang tidak bisa dimodifikasi
    }

    // Jika perlu, bisa menambahkan metode untuk menambah atau menghapus produk
    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(int id) {
        products.removeIf(product -> product.getId() == id);
    }
}
