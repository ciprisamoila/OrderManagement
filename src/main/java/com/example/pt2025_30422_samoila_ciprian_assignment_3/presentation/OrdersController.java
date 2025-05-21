package com.example.pt2025_30422_samoila_ciprian_assignment_3.presentation;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.BillBLL;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.ClientBLL;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.OrderBLL;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.ProductBLL;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Bill;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Order;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Product;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;

import java.util.List;
import java.util.Objects;

/**
 * Controller for the orders
 */
public class OrdersController {
    @FXML
    private Pane tablePane;
    @FXML
    private ComboBox<String> orderClientInsert;
    @FXML
    private ComboBox<String> orderProductInsert;
    @FXML
    private TextField orderQuantityInsert;

    /**
     * Instance of {@link ClientBLL} class
     */
    ClientBLL clientBLL = new ClientBLL();
    /**
     * Instance of {@link ProductBLL} class
     */
    ProductBLL productBLL = new ProductBLL();
    /**
     * Instance of {@link OrderBLL} class
     */
    OrderBLL orderBLL = new OrderBLL();
    /**
     * Instance of {@link BillBLL} class
     */
    BillBLL billBLL = new BillBLL();

    /**
     * Method for creating and showing the table
     */
    private void showTable() {
        TableView<Order> table = ControllerUtils.getTableFromList(orderBLL.findAllOrders());
        tablePane.getChildren().setAll(Objects.requireNonNullElseGet(table, () -> new Label("There are no orders in database!")));
    }

    /**
     * Method that shows the table and set values for check boxes at initialization
     */
    public void initialize() {
        List<String> clientsList = clientBLL.findAllClients().stream().map(client -> client.getId() + " -> " + client.getName()).toList();
        orderClientInsert.setItems(FXCollections.observableArrayList(clientsList));
        List<String> productsList = productBLL.findAllProducts().stream().map(product -> product.getId() + " -> " + product.getName()).toList();
        orderProductInsert.setItems(FXCollections.observableArrayList(productsList));
        showTable();
    }

    /**
     * Method that inserts a new order
     */
    public void onInsertOrderClick() {
        Order o;
        Product p;
        int quantity;
        try {
            quantity = Integer.parseInt(orderQuantityInsert.getText());
            int clientId = Integer.parseInt(orderClientInsert.getValue().split(" ")[0]);
            int productId = Integer.parseInt(orderProductInsert.getValue().split(" ")[0]);
            p = productBLL.findByIdProduct(productId);
            if (p.getStock() < quantity)
                throw new RuntimeException("Insufficient stock");

            o = new Order(orderBLL.getAndUpdateIndex(), clientId, productId, quantity, quantity * p.getPrice());
            orderBLL.validateOrder(o);
        } catch (NumberFormatException e) {
            Alert alert = ControllerUtils.getAlert("Quantity must be an integer");
            alert.showAndWait();
            return;
        } catch (RuntimeException e) {
            Alert alert = ControllerUtils.getAlert(e.getMessage());
            alert.showAndWait();
            return;
        }
        orderBLL.insertOrder(o);
        billBLL.insertBill(new Bill(billBLL.getAndUpdateIndex(), o.getClientId(), o.getProductId(), o.getQuantity(), o.getValue()));
        p.setStock(p.getStock() - quantity);
        productBLL.updateProduct(p);
        showTable();
        orderQuantityInsert.setText("");
    }
}
