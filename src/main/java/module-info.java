module org.example.lab4_map2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.sql;
    requires java.desktop;

    opens org.example.lab4_map2 to javafx.fxml;

    exports org.example.lab4_map2;

    opens org.example.lab4_map2.controllers to javafx.fxml;

    exports org.example.lab4_map2.controllers;
}