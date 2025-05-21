package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators.OrderQuantityValidator;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators.Validator;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.dao.OrderDAO;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Order;

import java.util.ArrayList;
import java.util.List;

/**
 * The class representing {@link Order} class in the Business Logic layer.
 * It validates the data and gives unique id's to entries
 */
public class OrderBLL {
    /**
     * List of classes used to validate the data fields
     */
    List<Validator<Order>> validatorList;
    /**
     * An instance of {@link OrderDAO} class
     */
    OrderDAO orderDAO;
    /**
     * The biggest order id present in the database
     */
    int orderIndex;

    /**
     * Constructor that initializes the list of validators and orderDAO field
     * orderIndex takes the value of the greatest id in the database table or zero if no entry exists
     */
    public OrderBLL() {
        validatorList = new ArrayList<>();
        validatorList.add(new OrderQuantityValidator());

        orderDAO = new OrderDAO();

        orderIndex = orderDAO.findAll().stream().map(Order::getId).max(Integer::compareTo).orElse(0);
    }

    /**
     * Method that increments the orderIndex field and returns it
     * @return the incremented value of orderIndex
     */
    public int getAndUpdateIndex() {
        orderIndex++;
        return orderIndex;
    }

    /**
     * Wrapper method for findAll method of DAO class
     * @return a list of all orders in database
     */
    public List<Order> findAllOrders() {
        return orderDAO.findAll();
    }

    /**
     * Method that validates the fields of {@link Order} object
     * @param o the order that needs to be validated
     */
    public void validateOrder(Order o) {
        for (Validator<Order> validator : validatorList) {
            validator.validate(o);
        }
    }

    /**
     * Wrapper method for insert method of DAO class.
     * It validates the data and throws an exception if the insertion was unsuccessful
     * @param o the order than needs to be inserted in database
     */
    public void insertOrder(Order o) {
        validateOrder(o);
        Order res = orderDAO.insert(o);
        if (res == null) {
            throw new RuntimeException("Could not insert " + o);
        }
    }
}
