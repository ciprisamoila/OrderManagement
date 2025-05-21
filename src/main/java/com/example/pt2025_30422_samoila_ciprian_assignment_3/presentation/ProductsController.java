package com.example.pt2025_30422_samoila_ciprian_assignment_3.presentation;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.ClientBLL;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.ProductBLL;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Product;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

import java.util.Objects;

/**
 * Controller for the products
 */
public class ProductsController {
    @FXML
    private Pane tablePane;
    @FXML
    private TextField productNameInsert;
    @FXML
    private TextField productStockInsert;
    @FXML
    private TextField productPriceInsert;
    @FXML
    private TextField productIdUpdate;
    @FXML
    private TextField productNameUpdate;
    @FXML
    private TextField productStockUpdate;
    @FXML
    private TextField productPriceUpdate;
    @FXML
    private TextField productIdDelete;

    /**
     * Instance of {@link ProductBLL} class
     */
    ProductBLL productBLL = new ProductBLL();

    /**
     * Method for creating and showing the table
     */
    private void showTable() {
        TableView<Product> table = ControllerUtils.getTableFromList(productBLL.findAllProducts());
        tablePane.getChildren().setAll(Objects.requireNonNullElseGet(table, () -> new Label("There are no products in database!")));
    }

    /**
     * Method that shows the table at initialization
     */
    public void initialize() {
        showTable();
    }

    /**
     * Method that inserts a product
     */
    public void onInsertProductClick() {
        Product p;
        int stock;
        double price;
        try {
            stock = Integer.parseInt(productStockInsert.getText());
            price = Double.parseDouble(productPriceInsert.getText());
            p = new Product(productBLL.getAndUpdateIndex(), productNameInsert.getText(), stock, price);
            productBLL.validateProduct(p);
        } catch (NumberFormatException e) {
            Alert alert = ControllerUtils.getAlert("Stock must be an integer and price a double");
            alert.showAndWait();
            return;
        } catch (RuntimeException e) {
            Alert alert = ControllerUtils.getAlert(e.getMessage());
            alert.showAndWait();
            return;
        }
        productBLL.insertProduct(p);
        showTable();
        productNameInsert.setText("");
        productStockInsert.setText("");
        productPriceInsert.setText("");
    }

    /**
     * Method that updates a product
     */
    public void onUpdateProductClick() {
        Product p;
        int id;
        int stock;
        double price;
        try {
            id = Integer.parseInt(productIdUpdate.getText());
            stock = Integer.parseInt(productStockUpdate.getText());
            price = Double.parseDouble(productPriceUpdate.getText());
            p = new Product(id, productNameUpdate.getText(), stock, price);
            productBLL.validateProduct(p);
            productBLL.updateProduct(p);
        } catch (NumberFormatException e) {
            Alert alert = ControllerUtils.getAlert("Id and stock must be integers and price a double");
            alert.showAndWait();
            return;
        } catch (RuntimeException e) {
            Alert alert = ControllerUtils.getAlert(e.getMessage());
            alert.showAndWait();
            return;
        }
        showTable();
        productIdUpdate.setText("");
        productNameUpdate.setText("");
        productStockUpdate.setText("");
        productPriceUpdate.setText("");
    }

    /**
     * Method that deletes a product
     */
    public void onDeleteProductClick() {
        int id;
        try {
            id = Integer.parseInt(productIdDelete.getText());
            productBLL.deleteProduct(id);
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
        productIdDelete.setText("");
    }
}
