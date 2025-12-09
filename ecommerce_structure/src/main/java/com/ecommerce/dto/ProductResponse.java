package com.ecommerce.dto;

import java.util.Objects;

public class ProductResponse {
    private int id;
    private String name;
    private int price;

    // Constructor
    public ProductResponse(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    // Setter (Jika diperlukan untuk mengubah nilai setelah objek dibuat)
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    // Override toString() untuk mempermudah debugging/logging
    @Override
    public String toString() {
        return "ProductResponse{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    // Implementasikan equals() dan hashCode() untuk perbandingan dan pengelolaan objek dalam koleksi
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductResponse that = (ProductResponse) o;
        return id == that.id && price == that.price && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price);
    }
}
