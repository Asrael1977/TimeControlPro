package timecontrolpro.servicio;

import java.time.LocalDateTime;
import java.util.List;

import timecontrolpro.dao.FichajeDAO;
import timecontrolpro.dao.TrabajadorDAO;
import timecontrolpro.modelo.Fichaje;
import timecontrolpro.modelo.TipoFichaje;
import timecontrolpro.modelo.Trabajador;
import timecontrolpro.modelo.Usuario;

/**
* Servicio de negocio para el registro y consulta de fichajes.
* El fichaje SOLO puede realizarlo el propio usuario sobre su trabajador asociado.
*/
public class FichajeService {

    private final FichajeDAO fichajeDAO = new FichajeDAO();
    private final TrabajadorDAO trabajadorDAO = new TrabajadorDAO();
    private final UsuarioService usuarioService = new UsuarioService();

    // -----------------------------
    // REGISTRAR ENTRADA (PROPIO USUARIO)
    // -----------------------------
    public boolean registrarEntrada(Usuario usuario) {

        if (!usuarioService.puedeFichar(usuario)) {
            throw new SecurityException("El usuario no tiene permiso para fichar");
        }

        Trabajador trabajador = obtenerTrabajadorDelUsuario(usuario);

        Fichaje ultimo = obtenerUltimoFichaje(trabajador.getIdTrabajador());

        if (ultimo != null && ultimo.getTipo() == TipoFichaje.ENTRADA) {
            throw new IllegalStateException(
                    "No se puede fichar ENTRADA sin haber fichado SALIDA previamente"
            );
        }

        Fichaje fichaje = new Fichaje(
                trabajador.getIdTrabajador(),
                TipoFichaje.ENTRADA,
                LocalDateTime.now()
        );

        return fichajeDAO.insertar(fichaje);
    }

    // -----------------------------
    // REGISTRAR SALIDA (PROPIO USUARIO)
    // -----------------------------
    public boolean registrarSalida(Usuario usuario) {

        if (!usuarioService.puedeFichar(usuario)) {
            throw new SecurityException("El usuario no tiene permiso para fichar");
        }

        Trabajador trabajador = obtenerTrabajadorDelUsuario(usuario);

        Fichaje ultimo = obtenerUltimoFichaje(trabajador.getIdTrabajador());

        if (ultimo == null) {
            throw new IllegalStateException(
                    "No se puede fichar SALIDA sin una ENTRADA previa"
            );
        }

        if (ultimo.getTipo() == TipoFichaje.SALIDA) {
            throw new IllegalStateException(
                    "No se puede fichar SALIDA dos veces seguidas"
            );
        }

        Fichaje fichaje = new Fichaje(
                trabajador.getIdTrabajador(),
                TipoFichaje.SALIDA,
                LocalDateTime.now()
        );

        return fichajeDAO.insertar(fichaje);
    }

    // -----------------------------
    // CONSULTAR FICHAJES PROPIOS
    // -----------------------------
    public List<Fichaje> listarMisFichajes(Usuario usuario) {

        if (!usuarioService.puedeConsultarSusFichajes(usuario)) {
            throw new SecurityException("No tiene permiso para consultar fichajes");
        }

        Trabajador trabajador = obtenerTrabajadorDelUsuario(usuario);

        return fichajeDAO.listarPorTrabajador(trabajador.getIdTrabajador());
    }

    // -----------------------------
    // CONSULTAR TODOS (ADMIN / AGENTE)
    // -----------------------------
    public List<Fichaje> listarTodos(Usuario usuario) {

        if (!usuarioService.puedeConsultarTodosLosFichajes(usuario)) {
            throw new SecurityException("No tiene permiso para consultar todos los fichajes");
        }

        return fichajeDAO.listarTodos();
    }

    // -----------------------------
    // MÉTODOS PRIVADOS DE APOYO
    // -----------------------------
    private Trabajador obtenerTrabajadorDelUsuario(Usuario usuario) {

        Trabajador trabajador = trabajadorDAO.buscarPorId(usuario.getIdUsuario());

        if (trabajador == null || !trabajador.isActivo()) {
            throw new IllegalStateException(
                    "El usuario no tiene un trabajador activo asociado"
            );
        }

        return trabajador;
    }

    private Fichaje obtenerUltimoFichaje(int idTrabajador) {

        List<Fichaje> fichajes = fichajeDAO.listarPorTrabajador(idTrabajador);

        if (fichajes.isEmpty()) {
            return null;
        }

        return fichajes.get(0);
    }
}
