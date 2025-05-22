package com.example.pt2025_30422_samoila_ciprian_assignment_3.presentation;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumnBase;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Class that contains utility methods for controllers
 */
public class ControllerUtils {
    /**
     * Method that generates a table from a list of entries
     * @param list the list of entries for which the table is generated
     * @return the {@link TableView} object
     * @param <T> the type of the objects
     */
    public static <T> TableView<T> getTableFromList(List<T> list) {
        if (list.isEmpty())
            return null;

        T item = list.getFirst();
        List<TableColumn<T, ?>> tableColumns = new ArrayList<>();
        Arrays.stream(item.getClass().getDeclaredFields())
                .map(Field::getName)
                .forEach(name -> {
                    TableColumn<T, ?> tableColumn = new TableColumn<>(name);
                    tableColumn.setCellValueFactory(new PropertyValueFactory<>(name));
                    tableColumns.add(tableColumn);
                });
//        for (Field field : item.getClass().getDeclaredFields()) {
//            TableColumn<T, ?> tableColumn = new TableColumn<>(field.getName());
//            tableColumn.setCellValueFactory(new PropertyValueFactory<>(field.getName()));
//            tableColumns.add(tableColumn);
//        }
        ObservableList<T> observableList = FXCollections.observableArrayList();
        observableList.addAll(list);

        TableView<T> tableView = new TableView<>();

        tableView.getColumns().addAll(tableColumns);
        tableView.getItems().addAll(observableList);

        Platform.runLater(() -> {
            double totalWidth = 0;
            tableView.getColumns().forEach(column -> {
                column.setEditable(false);
                column.setResizable(false);
                column.setReorderable(false);
            });
            totalWidth = tableView.getColumns().stream()
                    .map(TableColumnBase::getWidth)
                    .reduce(0.0, Double::sum);
//            for (TableColumn<T, ?> column : tableView.getColumns()) {
//                column.setEditable(false);
//                column.setResizable(false);
//                column.setReorderable(false);
//                totalWidth += column.getWidth();
//            }
            tableView.setPrefWidth(totalWidth);
        });

        return tableView;
    }

    /**
     * Method that creates an alert with a specific message
     * @param msg the message of the alert
     * @return the {@link Alert} object
     */
    public static Alert getAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(msg);
        alert.setHeaderText(null);
        alert.setTitle("Alert Box");

        return alert;
    }
}
