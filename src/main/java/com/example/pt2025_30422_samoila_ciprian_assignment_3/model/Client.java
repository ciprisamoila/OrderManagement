package com.example.pt2025_30422_samoila_ciprian_assignment_3.model;

/**
 * Client is the main entity used to model the clients
 */
public class Client {
    /**
     * The id of the client which is unique, and it is used as primary key in the database table
     */
    private int id;
    /**
     * The name of the client
     */
    private String name;
    /**
     * The email address of the client
     */
    private String email;
    /**
     * The address of the client
     */
    private String address;

    /**
     * Parameterless constructor for DAO class
     */
    public Client() {
    }

    public Client(int id, String name, String email, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
