package timecontrolpro.dao;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import timecontrolpro.modelo.Fichaje;
import timecontrolpro.modelo.TipoFichaje;
import timecontrolpro.util.ConexionBD;

public class FichajeDAO {

    // -----------------------------
    // INSERTAR FICHAJE
    // -----------------------------
    public boolean insertar(Fichaje f) {

        String sql = "INSERT INTO registros_fichaje (id_trabajador, tipo, fecha_hora) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, f.getIdTrabajador());
            ps.setString(2, f.getTipo().name());
            ps.setTimestamp(3, Timestamp.valueOf(f.getFechaHora()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar fichaje", e);
        }
    }

    // -----------------------------
    // FICHAJES POR TRABAJADOR
    // -----------------------------
    public List<Fichaje> listarPorTrabajador(int idTrabajador) {

        String sql = "SELECT * FROM registros_fichaje WHERE id_trabajador = ? ORDER BY fecha_hora DESC";
        List<Fichaje> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idTrabajador);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar fichajes", e);
        }

        return lista;
    }

    // -----------------------------
    // LISTAR TODOS
    // -----------------------------
    public List<Fichaje> listarTodos() {

        String sql = "SELECT * FROM registros_fichaje ORDER BY fecha_hora DESC";
        List<Fichaje> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar fichajes", e);
        }

        return lista;
    }

    // -----------------------------
    // MAPPER
    // -----------------------------
    private Fichaje mapear(ResultSet rs) throws SQLException {

        Fichaje f = new Fichaje();

        f.setIdRegistro(rs.getInt("id_registro"));
        f.setIdTrabajador(rs.getInt("id_trabajador"));
        f.setTipo(TipoFichaje.valueOf(rs.getString("tipo")));
        f.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());

        return f;
    }
}
