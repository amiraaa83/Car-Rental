package org.example.lab4_map2;

import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import org.example.lab4_map2.util.FileLoader;

public class HelloController {
    @FXML
    private BorderPane borderPane;

    @FXML
    protected void handleAddMasina() {
        Pane p = new FileLoader().getView("addPage");
        borderPane.setCenter(p);
    }

    @FXML
    protected void handleViewMasini() {
        Pane p = new FileLoader().getView("listPage");
        borderPane.setCenter(p);
    }

    @FXML
    protected void handleRentMasina() {
        Pane p = new FileLoader().getView("addRent");
        borderPane.setCenter(p);
    }

    @FXML
    protected void handleViewRentals() {
        Pane p = new FileLoader().getView("listRentPage");
        borderPane.setCenter(p);
    }
}