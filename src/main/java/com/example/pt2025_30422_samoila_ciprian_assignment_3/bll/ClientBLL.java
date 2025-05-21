package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators.ClientAddressValidator;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators.ClientNameValidator;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators.EmailValidator;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators.Validator;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.dao.ClientDAO;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Client;

import java.util.ArrayList;
import java.util.List;

/**
 * The class representing {@link Client} class in the Business Logic layer.
 * It validates the data and gives unique id's to entries
 */
public class ClientBLL {
    /**
     * List of classes used to validate the data fields
     */
    List<Validator<Client>> validatorList;
    /**
     * An instance of {@link ClientDAO} class
     */
    ClientDAO clientDAO;
    /**
     * The biggest client id present in the database
     */
    int clientIndex;

    /**
     * Constructor that initializes the list of validators and clientDAO field
     * clientIndex takes the value of the greatest id in the database table or zero if no entry exists
     */
    public ClientBLL() {
        validatorList = new ArrayList<>();
        validatorList.add(new ClientNameValidator());
        validatorList.add(new EmailValidator());
        validatorList.add(new ClientAddressValidator());

        clientDAO = new ClientDAO();

        clientIndex = clientDAO.findAll().stream().map(Client::getId).max(Integer::compareTo).orElse(0);
    }

    /**
     * Method that increments the clientIndex field and returns it
     * @return the incremented value of clientIndex
     */
    public int getAndUpdateIndex() {
        clientIndex++;
        return clientIndex;
    }

    /**
     * Wrapper method for findAll method of DAO class
     * @return a list of all clients in database
     */
    public List<Client> findAllClients() {
        return clientDAO.findAll();
    }

    /**
     * Method that validates the fields of {@link Client} object
     * @param c the client that needs to be validated
     */
    public void validateClient(Client c) {
        for (Validator<Client> validator : validatorList) {
            validator.validate(c);
        }
    }

    /**
     * Wrapper method for insert method of DAO class.
     * It validates the data and throws an exception if the insertion was unsuccessful
     * @param c the client than needs to be inserted in database
     */
    public void insertClient(Client c) {
        validateClient(c);
        Client res = clientDAO.insert(c);
        if (res == null) {
            throw new RuntimeException("Could not insert " + c);
        }
    }

    /**
     * Wrapper method for update method of DAO class.
     * It validates the data and throws an exception if the update was unsuccessful
     * @param c the client than needs to be updated in database
     */
    public void updateClient(Client c) {
        validateClient(c);
        Client res = clientDAO.update(c.getId(), c);
        if (res == null) {
            throw new RuntimeException("An entry with id = " + c.getId() + " does not exist!");
        }
    }

    /**
     * Wrapper method for delete method of DAO class.
     * It throws an exception if the deletion was unsuccessful
     * @param id the id of the client than needs to be deleted from database
     */
    public void deleteClient(int id) {
        Client res = clientDAO.delete(id);
        if (res == null) {
            throw new RuntimeException("An entry with id = " + id + " does not exist!");
        }
    }
}
