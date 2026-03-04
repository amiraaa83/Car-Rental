package org.example.lab4_map2.controllers;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.lab4_map2.domain.Inchiriere;
import org.example.lab4_map2.util.RentManage;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.ResourceBundle;

public class ListRentController implements Initializable {

    @FXML
    private TableView<Inchiriere> tableRentals;

    @FXML
    private TableColumn<Inchiriere, Integer> colId;
    @FXML
    private TableColumn<Inchiriere, String> colMasina;
    @FXML
    private TableColumn<Inchiriere, String> colStart;
    @FXML
    private TableColumn<Inchiriere, String> colEnd;

    @FXML
    private TextField deleteIdField;
    @FXML
    private Label statusLabel;

    private SimpleDateFormat dateFormatter = new SimpleDateFormat("MM/dd/yyyy");

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));

        colMasina.setCellValueFactory(cellData -> {
            if (cellData.getValue().getMasina() != null) {
                return new SimpleStringProperty(cellData.getValue().getMasina().getMarca() + " - "
                        + cellData.getValue().getMasina().getModel());
            }
            return new SimpleStringProperty("N/A");
        });

        colStart.setCellValueFactory(cellData -> {
            if (cellData.getValue().getDataInceput() != null) {
                return new SimpleStringProperty(dateFormatter.format(cellData.getValue().getDataInceput()));
            }
            return new SimpleStringProperty("");
        });

        colEnd.setCellValueFactory(cellData -> {
            if (cellData.getValue().getDataSfarsit() != null) {
                return new SimpleStringProperty(dateFormatter.format(cellData.getValue().getDataSfarsit()));
            }
            return new SimpleStringProperty("");
        });

        handleRefresh();
    }

    @FXML
    public void handleRefresh() {
        try {
            if (tableRentals != null) {
                List<Inchiriere> elements = RentManage.getInstance().getService().returnAll();
                if (elements != null) {
                    ObservableList<Inchiriere> observableList = FXCollections.observableArrayList(elements);
                    tableRentals.setItems(observableList);
                    tableRentals.refresh();
                    statusLabel.setText(""); // clear any past errors
                }
            }
        } catch (Exception exception) {
            System.err.println("Exception refreshing rentals: " + exception.getMessage());
            exception.printStackTrace();
        }
    }

    @FXML
    public void handleDelete() {
        String idText = deleteIdField.getText();
        if (idText == null || idText.trim().isEmpty()) {
            statusLabel.setText("Please enter an ID.");
            return;
        }

        try {
            int deleteId = Integer.parseInt(idText.trim());
            List<Inchiriere> elements = RentManage.getInstance().getService().returnAll();

            Inchiriere toDelete = null;
            for (Object obj : elements) {
                Inchiriere item = (Inchiriere) obj;
                if (item.getId() == deleteId) {
                    toDelete = item;
                    break;
                }
            }

            if (toDelete != null) {
                RentManage.getInstance().getService().delete(toDelete);
                statusLabel.setText("Successfully deleted rental ID " + deleteId);
                deleteIdField.clear();
                handleRefresh();
            } else {
                statusLabel.setText("Rental with ID " + deleteId + " not found.");
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid ID format.");
        } catch (Exception e) {
            statusLabel.setText("Error deleting rental: " + e.getMessage());
        }
    }
}
