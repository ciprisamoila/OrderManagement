package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.dao.BillDAO;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Bill;

import java.util.List;

/**
 * The class representing {@link Bill} class in the Business Logic layer.
 * It validates the data and gives unique id's to entries
 */
public class BillBLL {
    /**
     * An instance of {@link BillDAO} class
     */
    BillDAO billDAO;
    /**
     * The biggest client id present in the database
     */
    int billIndex;

    /**
     * Constructor that initializes the list of validators and billDAO field
     * billIndex takes the value of the greatest id in the database table or zero if no entry exists
     */
    public BillBLL() {
        billDAO = new BillDAO();

        billIndex = billDAO.findAll().stream().map(Bill::getId).max(Integer::compareTo).orElse(0);
    }

    /**
     * Method that increments the billIndex field and returns it
     * @return the incremented value of billIndex
     */
    public int getAndUpdateIndex() {
        billIndex++;
        return billIndex;
    }

    /**
     * Wrapper method for findAll method of DAO class
     * @return a list of all bills in database
     */
    public List<Bill> findAllBills() {
        return billDAO.findAll();
    }

    /**
     * Wrapper method for insert method of DAO class.
     * It throws an exception if the insertion was unsuccessful
     * @param b the bill than needs to be inserted in database
     */
    public void insertBill(Bill b) {
        Bill res = billDAO.insert(b);
        if (res == null) {
            throw new RuntimeException("Could not insert " + b);
        }
    }
}
