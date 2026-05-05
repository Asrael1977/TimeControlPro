package timecontrolpro.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
* Utilidad para cambiar escenas JavaFX.
*/
public class GestorEscenas {

    private GestorEscenas() {
    }

    public static void cambiarEscena(Stage stage, String fxml) {
        try {
            Parent root = FXMLLoader.load(
                    GestorEscenas.class.getResource("/timecontrolpro/vista/" + fxml)
            );
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            throw new RuntimeException("Error al cargar la escena: " + fxml, e);
        }
    }
}
