package org.example.lab4_map2.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.lab4_map2.domain.Masina;
import org.example.lab4_map2.util.EntityManage;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ListController implements Initializable {

    @FXML
    private TableView<Masina> tableMasini;

    @FXML
    private TableColumn<Masina, Integer> colId;

    @FXML
    private TableColumn<Masina, String> colMarca;

    @FXML
    private TableColumn<Masina, String> colModel;

    @FXML
    private javafx.scene.control.TextField deleteIdField;

    @FXML
    private javafx.scene.control.Label statusLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (colId != null)
            colId.setCellValueFactory(
                    cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId()));
        if (colMarca != null)
            colMarca.setCellValueFactory(
                    cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getMarca()));
        if (colModel != null)
            colModel.setCellValueFactory(
                    cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getModel()));

        handleRefresh();
    }

    @FXML
    public void handleRefresh() {
        try {
            System.out.println("handleRefresh() triggered!");
            if (tableMasini != null) {
                List<Masina> elements = EntityManage.getInstance().getService().returnAll();
                System.out.println("Fetched " + elements.size() + " masini from backend.");
                if (elements != null) {
                    ObservableList<Masina> observableList = FXCollections.observableArrayList(elements);
                    tableMasini.setItems(observableList);
                    System.out.println("Table items set to observable list.");
                    tableMasini.refresh();
                }
            } else {
                System.out.println("tableMasini is NULL!");
            }
        } catch (Exception exception) {
            System.out.println("Exception in handleRefresh: " + exception.getMessage());
            exception.printStackTrace();
        }
    }

    @FXML
    public void handleDelete() {
        try {
            if (deleteIdField.getText() == null || deleteIdField.getText().trim().isEmpty()) {
                statusLabel.setText("Please enter an ID to delete.");
                statusLabel.setTextFill(javafx.scene.paint.Color.RED);
                return;
            }

            int idToDelete = Integer.parseInt(deleteIdField.getText().trim());

            // Check if valid Masina exists
            boolean found = false;
            for (Object obj : EntityManage.getInstance().getService().returnAll()) {
                Masina m = (Masina) obj;
                if (m.getId() == idToDelete) {
                    found = true;
                    // Send to backend deletion
                    EntityManage.getInstance().getService().delete(m);
                    break;
                }
            }

            if (!found) {
                statusLabel.setText("No Masina found with ID: " + idToDelete);
                statusLabel.setTextFill(javafx.scene.paint.Color.RED);
            } else {
                statusLabel.setText("Masina deleted successfully.");
                statusLabel.setTextFill(javafx.scene.paint.Color.GREEN);
                deleteIdField.clear();
                handleRefresh(); // Update table instantly
            }

        } catch (NumberFormatException e) {
            statusLabel.setText("ID must be a valid number!");
            statusLabel.setTextFill(javafx.scene.paint.Color.RED);
        } catch (Exception exception) {
            statusLabel.setText("Error: " + exception.getMessage());
            statusLabel.setTextFill(javafx.scene.paint.Color.RED);
        }
    }
}
