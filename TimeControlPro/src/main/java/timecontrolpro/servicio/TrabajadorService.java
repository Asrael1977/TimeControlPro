package timecontrolpro.servicio;

import java.util.List;

import timecontrolpro.dao.TrabajadorDAO;
import timecontrolpro.modelo.Trabajador;

/**
* Servicio de negocio para la gestión de trabajadores.
* Centraliza la lógica y desacopla la interfaz del acceso a datos.
*/
public class TrabajadorService {

    private final TrabajadorDAO trabajadorDAO = new TrabajadorDAO();

    // -----------------------------
    // CREAR TRABAJADOR
    // -----------------------------
    public boolean crearTrabajador(Trabajador trabajador) {

        if (trabajador == null) {
            throw new IllegalArgumentException("El trabajador no puede ser null");
        }

        // Regla de negocio básica
        if (trabajador.getDni() == null || trabajador.getDni().isBlank()) {
            throw new IllegalArgumentException("El DNI es obligatorio");
        }

        return trabajadorDAO.insertar(trabajador);
    }

    // -----------------------------
    // OBTENER POR ID
    // -----------------------------
    public Trabajador obtenerPorId(int idTrabajador) {
        return trabajadorDAO.buscarPorId(idTrabajador);
    }

    // -----------------------------
    // LISTAR TODOS
    // -----------------------------
    public List<Trabajador> listarTodos() {
        return trabajadorDAO.listarTodos();
    }

    // -----------------------------
    // LISTAR ACTIVOS
    // -----------------------------
    public List<Trabajador> listarActivos() {
        return trabajadorDAO.listarActivos();
    }

    // -----------------------------
    // LISTAR INACTIVOS (INSPECCIÓN)
    // -----------------------------
    public List<Trabajador> listarInactivos() {
        return trabajadorDAO.listarInactivos();
    }

    // -----------------------------
    // ACTUALIZAR TRABAJADOR
    // -----------------------------
    public boolean actualizarTrabajador(Trabajador trabajador) {

        if (trabajador == null) {
            throw new IllegalArgumentException("El trabajador no puede ser null");
        }

        if (!trabajador.isActivo()) {
            throw new IllegalStateException("No se puede modificar un trabajador inactivo");
        }

        return trabajadorDAO.actualizar(trabajador);
    }

    // -----------------------------
    // DESACTIVAR (BORRADO LÓGICO)
    // -----------------------------
    public boolean desactivarTrabajador(int idTrabajador) {
        return trabajadorDAO.desactivar(idTrabajador);
    }
}