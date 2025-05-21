package com.example.pt2025_30422_samoila_ciprian_assignment_3.dao;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.connection.ConnectionFactory;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Bill;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Class used for insert, find operations on database for {@link Bill} objects
 */
public class BillDAO {
    /**
     * Used for logging
     */
    private static final Logger LOGGER = Logger.getLogger(BillDAO.class.getName());

    /**
     * Method that creates a SQL select script
     * @return SQL script as a string
     */
    private String createSelectAllQuery() {
        return "SELECT * " +
                "FROM `log` ";
    }

    /**
     * Method that creates a SQL insert script
     * @return SQL script as a string
     */
    private String createInsertQuery() {
        return "INSERT INTO `log` VALUES ( ?, ?, ?, ?, ?)";
    }

    /**
     * Method that parses a {@link ResultSet} object
     * @param resultSet the actual result set that needs to be parsed
     * @return a list containing the entries from the result set
     */
    private List<Bill> createObjects(ResultSet resultSet) {
        List<Bill> list = new ArrayList<>();
        try {
            while (resultSet.next()) {
                Bill instance = new Bill((Integer) resultSet.getObject("id"),
                        (Integer) resultSet.getObject("clientId"),
                        (Integer) resultSet.getObject("productId"),
                        (Integer) resultSet.getObject("quantity"),
                        (Double) resultSet.getObject("value"));
                list.add(instance);
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "BillDAO:createObjects " + e.getMessage());
        }

        return list;
    }

    /**
     * Method that finds all the entries from the database table of the class {@link Bill}
     * @return a list with all the objects extracted from the database
     */
    public List<Bill> findAll() {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = createSelectAllQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            resultSet = statement.executeQuery();

            return createObjects(resultSet);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "BillDAO:findAll " + e.getMessage());
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return null;
    }

    /**
     * Method that inserts a specific object into the corresponding database table
     * @param b the object that needs to be inserted
     * @return the object that was inserted if success, otherwise null
     */
    public Bill insert(Bill b) {
        Connection connection = null;
        PreparedStatement statement = null;
        String query = createInsertQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);

            statement.setInt(1, b.id());
            statement.setInt(2, b.clientId());
            statement.setInt(3, b.productId());
            statement.setInt(4, b.quantity());
            statement.setDouble(5, b.value());

            statement.execute();

            return b;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "BillDAO:insert " + e.getMessage());
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return null;
    }
}
