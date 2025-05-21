package com.example.pt2025_30422_samoila_ciprian_assignment_3.model;

/**
 * Order is the main entity used to model the orders
 */
public class Order {
    /**
     * The id of the order which is unique, and it is used as primary key in the database table
     */
    private int id;
    /**
     * The id of the client selected for this order
     */
    private int clientId;
    /**
     * The id of the product present in this order
     */
    private int productId;
    /**
     * The quantity of the ordered product
     */
    private int quantity;
    /**
     * The value of the order
     */
    private double value;

    /**
     * Parameterless constructor for DAO class
     */
    public Order() {
    }

    public Order(int id, int clientId, int productId, int quantity, double value) {
        this.id = id;
        this.clientId = clientId;
        this.productId = productId;
        this.quantity = quantity;
        this.value = value;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", productId=" + productId +
                ", quantity=" + quantity +
                ", value=" + value +
                '}';
    }
}
