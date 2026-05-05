package timecontrolpro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

import timecontrolpro.modelo.Rol;
import timecontrolpro.modelo.Usuario;
import timecontrolpro.util.ConexionBD;

public class UsuarioDAO {

    private static final String SQL_BUSCAR_POR_EMAIL =
            "SELECT * FROM usuarios WHERE email = ? AND activo = TRUE";

   
    public Usuario buscarPorEmail(String email) {

        Usuario usuario = null;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_POR_EMAIL)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setPasswordHash(rs.getString("password_hash"));
                    usuario.setRol(Rol.valueOf(rs.getString("rol").toUpperCase()));
                    usuario.setActivo(rs.getBoolean("activo"));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar usuario por email", e);
        }

        return usuario;
    }

    
    public Usuario login(String email, String password) {

        Usuario usuario = buscarPorEmail(email);

        if (usuario == null) {
            return null;
        }

        if (!usuario.isActivo()) {
            return null;
        }

        if (BCrypt.checkpw(password, usuario.getPasswordHash())) {
            return usuario;
        }

        return null;
    }
}