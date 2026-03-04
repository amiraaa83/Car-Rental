package org.example.lab4_map2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import org.example.lab4_map2.domain.Masina;
import org.example.lab4_map2.repository.DbRepository;
import org.example.lab4_map2.service.Service;
import org.example.lab4_map2.util.EntityManage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        try {
            EntityManage.setInstance(
                    new Service<Masina>(
                            new DbRepository<Masina>("jdbc:sqlite:src/main/java/database.db", Masina.class)));
            org.example.lab4_map2.util.RentManage
                    .setInstance(new Service<org.example.lab4_map2.domain.Inchiriere>(
                            new DbRepository<org.example.lab4_map2.domain.Inchiriere>(
                                    "jdbc:sqlite:src/main/java/database.db",
                                    org.example.lab4_map2.domain.Inchiriere.class)));

            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 1000, 600);
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
        } catch (Exception exception) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText("Error");
            alert.setContentText(exception.toString());

            alert.showAndWait();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}