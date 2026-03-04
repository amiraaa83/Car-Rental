
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.fxml.FXMLLoader;
import java.io.File;
import java.net.URL;

public class TestLoad {
    public static void main(String[] args) throws Exception {
        new JFXPanel(); // initializes JavaFX toolkit
        Platform.runLater(() -> {
            try {
                URL file = new File("src/main/resources/org/example/lab4_map2/listPage.fxml").toURI().toURL();
                new FXMLLoader().load(file);
                System.out.println("SUCCESS");
            } catch(Exception e) {
                e.printStackTrace();
            } finally {
                System.exit(0);
            }
        });
    }
}

