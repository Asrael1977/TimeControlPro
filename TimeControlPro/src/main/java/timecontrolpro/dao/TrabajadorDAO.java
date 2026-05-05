package timecontrolpro.dao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import timecontrolpro.modelo.Trabajador;
import timecontrolpro.util.ConexionBD;

/**
* DAO encargado de la gestión de trabajadores.
* Implementa borrado lógico mediante el campo 'activo'.
*/
public class TrabajadorDAO {

    // -----------------------------
    // INSERTAR TRABAJADOR
    // -----------------------------
    public boolean insertar(Trabajador t) {
        String sql = """
            INSERT INTO trabajadores
            (id_usuario, nombre, apellidos, dni, fecha_alta, activo)
            VALUES (?, ?, ?, ?, ?, TRUE)
        """;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, t.getIdUsuario());
            ps.setString(2, t.getNombre());
            ps.setString(3, t.getApellidos());
            ps.setString(4, t.getDni());
            ps.setDate(5, Date.valueOf(t.getFechaAlta()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar trabajador", e);
        }
    }

    // -----------------------------
    // BUSCAR POR ID
    // -----------------------------
    public Trabajador buscarPorId(int id) {
        String sql = "SELECT * FROM trabajadores WHERE id_trabajador = ?";
        Trabajador t = null;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    t = mapear(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar trabajador", e);
        }

        return t;
    }

    // -----------------------------
    // LISTAR TODOS
    // -----------------------------
    public List<Trabajador> listarTodos() {
        String sql = "SELECT * FROM trabajadores";
        List<Trabajador> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar trabajadores", e);
        }

        return lista;
    }

    // -----------------------------
    // LISTAR ACTIVOS
    // -----------------------------
    public List<Trabajador> listarActivos() {
        String sql = "SELECT * FROM trabajadores WHERE activo = TRUE";
        List<Trabajador> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar trabajadores activos", e);
        }

        return lista;
    }

    // -----------------------------
    // LISTAR INACTIVOS (INSPECCIÓN)
    // -----------------------------
    public List<Trabajador> listarInactivos() {
        String sql = "SELECT * FROM trabajadores WHERE activo = FALSE";
        List<Trabajador> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar trabajadores inactivos", e);
        }

        return lista;
    }

    // -----------------------------
    // ACTUALIZAR TRABAJADOR ACTIVO
    // -----------------------------
    public boolean actualizar(Trabajador t) {
        String sql = """
            UPDATE trabajadores
            SET nombre = ?, apellidos = ?, dni = ?, fecha_alta = ?
            WHERE id_trabajador = ? AND activo = TRUE
        """;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getNombre());
            ps.setString(2, t.getApellidos());
            ps.setString(3, t.getDni());
            ps.setDate(4, Date.valueOf(t.getFechaAlta()));
            ps.setInt(5, t.getIdTrabajador());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar trabajador", e);
        }
    }

    // -----------------------------
    // DESACTIVAR (BORRADO LÓGICO)
    // -----------------------------
    public boolean desactivar(int id) {
        String sql = "UPDATE trabajadores SET activo = FALSE WHERE id_trabajador = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al desactivar trabajador", e);
        }
    }

    // -----------------------------
    // MAPPER
    // -----------------------------
    private Trabajador mapear(ResultSet rs) throws SQLException {
        Trabajador t = new Trabajador();
        t.setIdTrabajador(rs.getInt("id_trabajador"));
        t.setIdUsuario(rs.getInt("id_usuario"));
        t.setNombre(rs.getString("nombre"));
        t.setApellidos(rs.getString("apellidos"));
        t.setDni(rs.getString("dni"));
        t.setFechaAlta(rs.getDate("fecha_alta").toLocalDate());
        t.setActivo(rs.getBoolean("activo"));
        return t;
    }
}