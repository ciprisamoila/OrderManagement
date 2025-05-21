package com.example.pt2025_30422_samoila_ciprian_assignment_3.connection;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * ConnectionFactory is the class used for accessing the mySQL database
 */
public class ConnectionFactory {
    /**
     * Used for logging the error messages
     */
    private static final Logger LOGGER = Logger.getLogger(ConnectionFactory.class.getName());
    /**
     * The reference of the mySQL driver
     */
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    /**
     * The URL of the database
     */
    private static final String DB_URL = "jdbc:mysql://localhost:3306/orders_db";
    /**
     * Username for accessing the database
     */
    private static final String USER = "root";
    /**
     * Password for accessing the database
     */
    private static final String PASS = "root";

    /**
     * The only instance of a Singleton class
     */
    private static final ConnectionFactory singleInstance = new ConnectionFactory();

    /**
     * The constructor that can be called only once
     */
    private ConnectionFactory() {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Driver class not found!");
        }
    }

    /**
     * Method used for initializing a connection with the database using the credentials
     * @return the corresponding {@link Connection} object
     */
    private Connection createConnection() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(DB_URL, USER, PASS);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Failed to connect to database");
        }
        return connection;
    }

    /**
     * Public method for distributing the connection
     * @return the connection created by the single instance of the class
     */
    public static Connection getConnection() {
        return singleInstance.createConnection();
    }

    /**
     * Method used to close a specific connection
     * @param connection the connection we want to close
     */
    public static void close(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Failed to close the connection");
            }
        }
    }

    /**
     * Method used to close a specific statement
     * @param statement the statement we want to close
     */
    public static void close(Statement statement) {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Failed to close the statement");
            }
        }
    }

    /**
     * Method used to close a specific result set
     * @param resultSet the result set we want to close
     */
    public static void close(ResultSet resultSet) {
        if (resultSet != null) {
            try {
                resultSet.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Failed to close the result set");
            }
        }
    }
}
