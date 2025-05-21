package com.example.pt2025_30422_samoila_ciprian_assignment_3.dao;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.connection.ConnectionFactory;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Main class used for operations in database
 * @param <T> The class for which we model the operations
 */
public class AbstractDAO<T> {
    /**
     * Used for logging
     */
    protected static final Logger LOGGER = Logger.getLogger(AbstractDAO.class.getName());

    /**
     * The type of the generic class {@link T}
     */
    private final Class<T> type;

    /**
     * The constructor initializes the type parameter
     */
    @SuppressWarnings("unchecked")
    public AbstractDAO() {
        type = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * Method that creates a SQL select by id script
     * @return SQL script as a string
     */
    private String createSelectByIdQuery() {
        return "SELECT * " +
                "FROM `" + type.getSimpleName() + "` " +
                "WHERE id = ?";
    }

    /**
     * Method that creates a SQL select script
     * @return SQL script as a string
     */
    private String createSelectAllQuery() {
        return "SELECT * " +
                "FROM `" + type.getSimpleName() + "` ";
    }

    /**
     * Method that creates a SQL insert script
     * @return SQL script as a string
     */
    private String createInsertQuery() {
        return "INSERT INTO `" +
                type.getSimpleName() + "` " +
                "VALUES ( " +
                "? , ".repeat(type.getDeclaredFields().length - 1) +
                "? )";
    }

    /**
     * Method that creates a SQL update script
     * @return SQL script as a string
     */
    private String createUpdateQuery() {
        StringBuilder sb = new StringBuilder("UPDATE `" + type.getSimpleName() + "` SET ");
        for (Field field : type.getDeclaredFields()) {
            String fieldName = field.getName();
            sb.append(fieldName).append(" = ?,");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append("WHERE id = ?");

        return sb.toString();
    }

    /**
     * Method that creates a SQL delete script
     * @return SQL script as a string
     */
    private String createDeleteQuery() {
        return "DELETE FROM `" + type.getSimpleName() + "` " +
                "WHERE id = ?";
    }

    /**
     * Method that parses a {@link ResultSet} object
     * @param resultSet the actual result set that needs to be parsed
     * @return a list containing the entries from the result set
     */
    @SuppressWarnings("unchecked")
    private List<T> createObjects(ResultSet resultSet) {
        List<T> list = new ArrayList<>();
        Constructor<T>[] constructors = (Constructor<T>[]) type.getDeclaredConstructors();
        Constructor<T> constructor = Arrays.stream(constructors).filter(c -> c.getGenericParameterTypes().length == 0).findFirst().orElse(null);
        if (constructor != null) {
            try {
                while (resultSet.next()) {
                    constructor.setAccessible(true);
                    T instance = constructor.newInstance();
                    for (Field field : type.getDeclaredFields()) {
                        String fieldName = field.getName();
                        Object value = resultSet.getObject(fieldName);
                        PropertyDescriptor propertyDescriptor = new PropertyDescriptor(fieldName, type);
                        Method method = propertyDescriptor.getWriteMethod();
                        method.invoke(instance, value);
                    }
                    list.add(instance);
                }
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, type.getName() + "DAO:createObjects " + e.getMessage());
            }
        }

        return list;
    }

    /**
     * Method that finds in the database table an entry with a specific id
     * @param id the id for which we want to find the entry
     * @return an object of type {@link T} containing the entry from the database table
     */
    public T findById(int id) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = createSelectByIdQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            resultSet = statement.executeQuery();

            List<T> valueList = createObjects(resultSet);

            return valueList.isEmpty() ? null : valueList.getFirst();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findById " + e.getMessage());
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return null;
    }

    /**
     * Method that finds all the entries from the database table of the class {@link T}
     * @return a list with all the objects extracted from the database
     */
    public List<T> findAll() {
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
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findAll " + e.getMessage());
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return null;
    }

    /**
     * Method that inserts a specific object into the corresponding database table
     * @param t the object that needs to be inserted
     * @return the object that was inserted if success, otherwise null
     */
    public T insert(T t) {
        Connection connection = null;
        PreparedStatement statement = null;
        String query = createInsertQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            int i = 0;
            for (Field field : type.getDeclaredFields()) {
                i++;
                String fieldName = field.getName();
                PropertyDescriptor propertyDescriptor = new PropertyDescriptor(fieldName, type);
                Method method = propertyDescriptor.getReadMethod();
                Object value = method.invoke(t);
                String fieldType = field.getType().getSimpleName();
                switch (fieldType) {
                    case "String": statement.setString(i, (String) value);
                    break;
                    case "int": statement.setInt(i, (int) value);
                    break;
                    case "double": statement.setDouble(i, (double) value);
                    break;
                }
            }
            statement.execute();

            return t;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:insert " + e.getMessage());
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return null;
    }

    /**
     * Method that updates an object in the database
     * @param id the id where the object is placed in the corresponding table
     * @param t the object that needs to be updated
     * @return the object that was updated if success, otherwise null
     */
    public T update(int id, T t) {
        Connection connection = null;
        PreparedStatement statement = null;
        String query = createUpdateQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            int i = 0;
            for (Field field : type.getDeclaredFields()) {
                i++;
                String fieldName = field.getName();
                PropertyDescriptor propertyDescriptor = new PropertyDescriptor(fieldName, type);
                Method method = propertyDescriptor.getReadMethod();
                Object value = method.invoke(t);
                String fieldType = field.getType().getSimpleName();
                switch (fieldType) {
                    case "String": statement.setString(i, (String) value);
                        break;
                    case "int": statement.setInt(i, (int) value);
                        break;
                    case "double": statement.setDouble(i, (double) value);
                        break;
                }
            }
            i++;
            statement.setInt(i, id);
            statement.execute();

            return t;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:update " + e.getMessage());
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return null;
    }

    /**
     * Method that deletes an object in the database
     * @param id the id where the object is placed in the corresponding table
     * @return the object that was deleted if success, otherwise null
     */
    public T delete(int id) {
        Connection connection = null;
        PreparedStatement statement = null;

        T value = findById(id);
        if (value == null)
            return null;

        String query = createDeleteQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            statement.execute();

            return value;
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:delete " + e.getMessage());
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return null;
    }
}
