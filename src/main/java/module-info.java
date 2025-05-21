module com.example.pt2025_30422_samoila_ciprian_assignment_3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires mysql.connector.j;
    requires java.sql;
    requires java.desktop;


    opens com.example.pt2025_30422_samoila_ciprian_assignment_3 to javafx.fxml;
    exports com.example.pt2025_30422_samoila_ciprian_assignment_3;
    exports com.example.pt2025_30422_samoila_ciprian_assignment_3.presentation;
    opens com.example.pt2025_30422_samoila_ciprian_assignment_3.presentation to javafx.fxml;
    exports com.example.pt2025_30422_samoila_ciprian_assignment_3.model;
    opens com.example.pt2025_30422_samoila_ciprian_assignment_3.model to javafx.fxml;
}