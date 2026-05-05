package timecontrolpro.dao;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import timecontrolpro.modelo.Descanso;
import timecontrolpro.modelo.TipoDescanso;
import timecontrolpro.util.ConexionBD;

public class DescansoDAO {

    // -----------------------------
    // INSERTAR DESCANSO
    // -----------------------------
    public boolean insertar(Descanso d) {

        String sql = "INSERT INTO descansos (id_trabajador, tipo, fecha_inicio, fecha_fin) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, d.getIdTrabajador());
            ps.setString(2, d.getTipo().name());
            ps.setTimestamp(3, Timestamp.valueOf(d.getFechaInicio()));

            if (d.getFechaFin() != null) {
                ps.setTimestamp(4, Timestamp.valueOf(d.getFechaFin()));
            } else {
                ps.setNull(4, Types.TIMESTAMP);
            }

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar descanso", e);
        }
    }

    // -----------------------------
    // FINALIZAR DESCANSO (PAUSA)
    // -----------------------------
    public boolean finalizar(int idDescanso, LocalDateTime fechaFin) {

        String sql = "UPDATE descansos SET fecha_fin = ? WHERE id_descanso = ? AND fecha_fin IS NULL";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setTimestamp(1, Timestamp.valueOf(fechaFin));
            ps.setInt(2, idDescanso);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al finalizar descanso", e);
        }
    }

    // -----------------------------
    // LISTAR POR TRABAJADOR
    // -----------------------------
    public List<Descanso> listarPorTrabajador(int idTrabajador) {

        String sql = "SELECT * FROM descansos WHERE id_trabajador = ? ORDER BY fecha_inicio DESC";
        List<Descanso> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idTrabajador);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar descansos", e);
        }

        return lista;
    }

    // -----------------------------
    // MAPPER
    // -----------------------------
    private Descanso mapear(ResultSet rs) throws SQLException {

        Descanso d = new Descanso();

        d.setIdDescanso(rs.getInt("id_descanso"));
        d.setIdTrabajador(rs.getInt("id_trabajador"));

        d.setTipo(TipoDescanso.valueOf(rs.getString("tipo")));

        d.setFechaInicio(rs.getTimestamp("fecha_inicio").toLocalDateTime());

        Timestamp fin = rs.getTimestamp("fecha_fin");
        if (fin != null) {
            d.setFechaFin(fin.toLocalDateTime());
        }

        return d;
    }
}
