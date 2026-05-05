package timecontrolpro.controladorfx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import timecontrolpro.dao.UsuarioDAO;
import timecontrolpro.modelo.Rol;
import timecontrolpro.modelo.Usuario;
import timecontrolpro.util.GestorEscenas;
import timecontrolpro.util.Sesion;

public class LoginController {

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblError;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    // -----------------------------
    // ACCIÓN LOGIN
    // -----------------------------
    @FXML
    private void login() {

        lblError.setText("");

        String email = txtEmail.getText();
        String password = txtPassword.getText();

        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            lblError.setText("Debe introducir email y contraseña");
            return;
        }

        Usuario usuario = usuarioDAO.login(email, password);

        if (usuario == null) {
            lblError.setText("Credenciales incorrectas");
            return;
        }

        // Guardar usuario autenticado
        Sesion.setUsuarioActual(usuario);

        // Cambiar de vista según rol
        Stage stage = (Stage) txtEmail.getScene().getWindow();

        if (usuario.getRol() == Rol.TRABAJADOR) {
            GestorEscenas.cambiarEscena(stage, "vista_trabajador.fxml");
        } else {
            GestorEscenas.cambiarEscena(stage, "vista_admin.fxml");
        }
    }
}
