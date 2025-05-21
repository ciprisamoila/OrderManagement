package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators.*;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.dao.ProductDAO;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Product;

import java.util.ArrayList;
import java.util.List;

/**
 * The class representing {@link Product} class in the Business Logic layer.
 * It validates the data and gives unique id's to entries
 */
public class ProductBLL {
    /**
     * List of classes used to validate the data fields
     */
    List<Validator<Product>> validatorList;
    /**
     * An instance of {@link ProductDAO} class
     */
    ProductDAO productDAO;
    /**
     * The biggest product id present in the database
     */
    int productIndex;

    /**
     * Constructor that initializes the list of validators and productDAO field
     * productIndex takes the value of the greatest id in the database table or zero if no entry exists
     */
    public ProductBLL() {
        validatorList = new ArrayList<>();
        validatorList.add(new ProductNameValidator());
        validatorList.add(new ProductStockValidator());
        validatorList.add(new ProductPriceValidator());

        productDAO = new ProductDAO();

        productIndex = productDAO.findAll().stream().map(Product::getId).max(Integer::compareTo).orElse(0);
    }

    /**
     * Method that increments the productIndex field and returns it
     * @return the incremented value of productIndex
     */
    public int getAndUpdateIndex() {
        productIndex++;
        return productIndex;
    }

    /**
     * Wrapper method for findById method of DAO class.
     * It throws an exception if the entry with the given id was not found
     * @param id the id used for searching the product
     * @return the product with the specific id in the database
     */
    public Product findByIdProduct(int id) {
        Product res = productDAO.findById(id);
        if (res == null) {
            throw new RuntimeException("An entry with id = " + id + " does not exist!");
        }
        return res;
    }

    /**
     * Wrapper method for findAll method of DAO class
     * @return a list of all products in database
     */
    public List<Product> findAllProducts() {
        return productDAO.findAll();
    }

    /**
     * Method that validates the fields of {@link Product} object
     * @param p the product that needs to be validated
     */
    public void validateProduct(Product p) {
        for (Validator<Product> validator : validatorList) {
            validator.validate(p);
        }
    }

    /**
     * Wrapper method for insert method of DAO class.
     * It validates the data and throws an exception if the insertion was unsuccessful
     * @param p the product than needs to be inserted in database
     */
    public void insertProduct(Product p) {
        validateProduct(p);
        Product res = productDAO.insert(p);
        if (res == null) {
            throw new RuntimeException("Could not insert " + p);
        }
    }

    /**
     * Wrapper method for update method of DAO class.
     * It validates the data and throws an exception if the update was unsuccessful
     * @param p the product than needs to be updated in database
     */
    public void updateProduct(Product p) {
        validateProduct(p);
        Product res = productDAO.update(p.getId(), p);
        if (res == null) {
            throw new RuntimeException("An entry with id = " + p.getId() + " does not exist!");
        }
    }

    /**
     * Wrapper method for delete method of DAO class.
     * It throws an exception if the deletion was unsuccessful
     * @param id the id of the product than needs to be deleted from database
     */
    public void deleteProduct(int id) {
        Product res = productDAO.delete(id);
        if (res == null) {
            throw new RuntimeException("An entry with id = " + id + " does not exist!");
        }
    }
}
