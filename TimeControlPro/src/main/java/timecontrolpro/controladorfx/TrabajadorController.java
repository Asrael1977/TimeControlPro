package timecontrolpro.controladorfx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import timecontrolpro.modelo.Usuario;
import timecontrolpro.servicio.FichajeService;
import timecontrolpro.util.Sesion;

/**
* Controller de la vista del trabajador.
* Permite fichar entrada y salida mostrando mensajes de estado.
*/
public class TrabajadorController {

    @FXML
    private Label lblUsuario;

    @FXML
    private Label lblMensaje;

    private final FichajeService fichajeService = new FichajeService();

    // -----------------------------
    // INICIALIZACIÓN
    // -----------------------------
    @FXML
    private void initialize() {

        Usuario usuario = Sesion.getUsuarioActual();

        if (usuario != null) {
            lblUsuario.setText("Usuario: " + usuario.getEmail());
        }

        lblMensaje.setText("");
        lblMensaje.getStyleClass().clear();
    }

    // -----------------------------
    // FICHAR ENTRADA
    // -----------------------------
    @FXML
    private void ficharEntrada() {

        try {
            fichajeService.registrarEntrada(Sesion.getUsuarioActual());

            lblMensaje.setText("✅ Entrada registrada correctamente");
            lblMensaje.getStyleClass().setAll("mensaje-ok");

        } catch (Exception e) {
            lblMensaje.setText("❌ " + e.getMessage());
            lblMensaje.getStyleClass().setAll("mensaje-error");
        }
    }

    // -----------------------------
    // FICHAR SALIDA
    // -----------------------------
    @FXML
    private void ficharSalida() {

        try {
            fichajeService.registrarSalida(Sesion.getUsuarioActual());

            lblMensaje.setText("✅ Salida registrada correctamente");
            lblMensaje.getStyleClass().setAll("mensaje-ok");

        } catch (Exception e) {
            lblMensaje.setText("❌ " + e.getMessage());
            lblMensaje.getStyleClass().setAll("mensaje-error");
        }
    }
}
