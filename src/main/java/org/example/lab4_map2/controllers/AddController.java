package org.example.lab4_map2.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import org.example.lab4_map2.domain.Masina;
import org.example.lab4_map2.util.EntityManage;

public class AddController {

    @FXML
    private TextField marca;

    @FXML
    private TextField model;

    @FXML
    private Label statusLabel;

    @FXML
    public void handleAdd() {
        try {
            if (marca.getText() != null && !marca.getText().trim().isEmpty() &&
                    model.getText() != null && !model.getText().trim().isEmpty()) {

                int id = EntityManage.getInstance().getService().getId();
                Masina a = new Masina(id, marca.getText(), model.getText());
                EntityManage.getInstance().getService().add(a);

                statusLabel.setText("Masina added successfully!");
                statusLabel.setTextFill(Color.GREEN);
                marca.clear();
                model.clear();
            } else {
                statusLabel.setText("Please fill all fields!");
                statusLabel.setTextFill(Color.RED);
            }
        } catch (Exception exception) {
            statusLabel.setText("Error: " + exception.getMessage());
            statusLabel.setTextFill(Color.RED);
        }
    }
}
