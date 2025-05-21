package com.example.pt2025_30422_samoila_ciprian_assignment_3.presentation;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.BillBLL;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Bill;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.Pane;

import java.util.Objects;

/**
 * Controller for the bills
 */
public class BillsController {
    @FXML
    private Pane tablePane;

    /**
     * Instance of {@link BillBLL} class
     */
    BillBLL billBLL = new BillBLL();

    /**
     * Method for creating and showing the table
     */
    private void showTable() {
        TableView<Bill> table = ControllerUtils.getTableFromList(billBLL.findAllBills());
        tablePane.getChildren().setAll(Objects.requireNonNullElseGet(table, () -> new Label("There are no bills in database!")));
    }

    /**
     * Method that shows the table at initialization
     */
    public void initialize() {
        showTable();
    }
}
