package org.example.lab4_map2.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import org.example.lab4_map2.domain.Inchiriere;
import org.example.lab4_map2.domain.Masina;
import org.example.lab4_map2.util.EntityManage;
import org.example.lab4_map2.util.RentManage;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class AddRentController {

    @FXML
    private TextField masinaId;

    @FXML
    private DatePicker startDate;

    @FXML
    private DatePicker endDate;

    @FXML
    private Label statusLabel;

    @FXML
    public void handleRent() {
        try {
            if (masinaId.getText() == null || masinaId.getText().trim().isEmpty() ||
                    startDate.getValue() == null || endDate.getValue() == null) {

                statusLabel.setText("Please fill all fields!");
                statusLabel.setTextFill(Color.RED);
                return;
            }

            int mId = Integer.parseInt(masinaId.getText().trim());
            Masina masina = null;

            // Find Masina
            for (Object obj : EntityManage.getInstance().getService().returnAll()) {
                Masina m = (Masina) obj;
                if (m.getId() == mId) {
                    masina = m;
                    break;
                }
            }

            if (masina == null) {
                statusLabel.setText("Masina with ID " + mId + " not found!");
                statusLabel.setTextFill(Color.RED);
                return;
            }

            // Convert DatePicker LocalDate to java.util.Date
            LocalDate startLocal = startDate.getValue();
            LocalDate endLocal = endDate.getValue();

            Date dateInceput = Date.from(startLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());
            Date dateSfarsit = Date.from(endLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());

            if (dateSfarsit.before(dateInceput)) {
                statusLabel.setText("End Date cannot be before Start Date!");
                statusLabel.setTextFill(Color.RED);
                return;
            }

            int rentId = RentManage.getInstance().getService().getId();
            Inchiriere rent = new Inchiriere(rentId, masina, dateInceput, dateSfarsit);
            RentManage.getInstance().getService().add(rent);

            statusLabel.setText("Rent saved successfully!");
            statusLabel.setTextFill(Color.GREEN);

            masinaId.clear();
            startDate.setValue(null);
            endDate.setValue(null);

        } catch (NumberFormatException e) {
            statusLabel.setText("Masina ID must be a valid number!");
            statusLabel.setTextFill(Color.RED);
        } catch (Exception exception) {
            statusLabel.setText("Error: " + exception.getMessage());
            statusLabel.setTextFill(Color.RED);
        }
    }
}
