package com.example.pt2025_30422_samoila_ciprian_assignment_3.model;

/**
 * Product is the main entity used to model the products
 */
public class Product {
    /**
     * The id of the product which is unique, and it is used as primary key in the database table
     */
    private int id;
    /**
     * The name of the product
     */
    private String name;
    /**
     * The number of products of this type on stock
     */
    private int stock;
    /**
     * The price of one product
     */
    private double price;

    /**
     * Parameterless constructor for DAO class
     */
    public Product() {
    }

    public Product(int id, String name, int stock, double price) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", stock=" + stock +
                ", price=" + price +
                '}';
    }
}
