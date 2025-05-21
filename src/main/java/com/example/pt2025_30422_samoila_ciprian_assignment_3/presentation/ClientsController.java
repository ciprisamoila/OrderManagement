package com.example.pt2025_30422_samoila_ciprian_assignment_3.presentation;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.ClientBLL;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Client;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

import java.util.Objects;

/**
 * Controller for the clients
 */
public class ClientsController {
    @FXML
    private Pane tablePane;
    @FXML
    private TextField clientNameInsert;
    @FXML
    private TextField clientEmailInsert;
    @FXML
    private TextField clientAddressInsert;
    @FXML
    private TextField clientIdUpdate;
    @FXML
    private TextField clientNameUpdate;
    @FXML
    private TextField clientEmailUpdate;
    @FXML
    private TextField clientAddressUpdate;
    @FXML
    private TextField clientIdDelete;

    /**
     * Instance of {@link ClientBLL} class
     */
    ClientBLL clientBLL = new ClientBLL();

    /**
     * Method for creating and showing the table
     */
    private void showTable() {
        TableView<Client> table = ControllerUtils.getTableFromList(clientBLL.findAllClients());
        tablePane.getChildren().setAll(Objects.requireNonNullElseGet(table, () -> new Label("There are no clients in database!")));
    }

    /**
     * Method that shows the table at initialization
     */
    public void initialize() {
        showTable();
    }

    /**
     * Method that inserts a new client
     */
    public void onInsertClientClick() {
        Client c = new Client(clientBLL.getAndUpdateIndex(), clientNameInsert.getText(), clientEmailInsert.getText(), clientAddressInsert.getText());
        try {
            clientBLL.validateClient(c);
        } catch (RuntimeException e) {
            Alert alert = ControllerUtils.getAlert(e.getMessage());
            alert.showAndWait();
            return;
        }
        clientBLL.insertClient(c);
        showTable();
        clientNameInsert.setText("");
        clientEmailInsert.setText("");
        clientAddressInsert.setText("");
    }

    /**
     * Method that updates a client
     */
    public void onUpdateClientClick() {
        Client c;
        int id;
        try {
            id = Integer.parseInt(clientIdUpdate.getText());
            c = new Client(id, clientNameUpdate.getText(), clientEmailUpdate.getText(), clientAddressUpdate.getText());
            clientBLL.validateClient(c);
            clientBLL.updateClient(c);
        } catch (NumberFormatException e) {
            Alert alert = ControllerUtils.getAlert("Id not a number");
            alert.showAndWait();
            return;
        } catch (RuntimeException e) {
            Alert alert = ControllerUtils.getAlert(e.getMessage());
            alert.showAndWait();
            return;
        }
        showTable();
        clientIdUpdate.setText("");
        clientNameUpdate.setText("");
        clientEmailUpdate.setText("");
        clientAddressUpdate.setText("");
    }

    /**
     * Method that deletes a client
     */
    public void onDeleteClientClick() {
        int id;
        try {
            id = Integer.parseInt(clientIdDelete.getText());
            clientBLL.deleteClient(id);
        } catch (NumberFormatException e) {
            Alert alert = ControllerUtils.getAlert("Id not a number");
            alert.showAndWait();
            return;
        } catch (RuntimeException e) {
            Alert alert = ControllerUtils.getAlert(e.getMessage());
            alert.showAndWait();
            return;
        }
        showTable();
        clientIdDelete.setText("");
    }
}
