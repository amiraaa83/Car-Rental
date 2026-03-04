package org.example.lab4_map2.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;
import org.example.lab4_map2.HelloApplication;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;

public class FileLoader {
    private Pane view;

    public Pane getView(String fileName) {

        try {
            URL file = HelloApplication.class.getResource(fileName + ".fxml");
            if (file == null)
                throw new FileNotFoundException();
            view = new FXMLLoader().load(file);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("FAILED TO LOAD FXML: " + e.getMessage());
            throw new RuntimeException(e);
        }

        return view;
    }
}
