package timecontrolpro.servicio;

import timecontrolpro.modelo.Rol;
import timecontrolpro.modelo.Usuario;

/**
* Servicio de autorización del sistema.
* Centraliza las reglas de qué acciones puede realizar un usuario
* en función de su rol y estado.
*
* Este servicio NO gestiona login ni acceso a datos.
*/
public class UsuarioService {

    // -----------------------------
    // VALIDACIÓN BASE DEL USUARIO
    // -----------------------------
    private void validarUsuario(Usuario usuario) {

        if (usuario == null) {
            throw new IllegalArgumentException("Usuario no autenticado");
        }

        if (!usuario.isActivo()) {
            throw new SecurityException("El usuario está inactivo");
        }
    }

    // -----------------------------
    // FICHAJE
    // -----------------------------
    /**
     * Indica si el usuario puede fichar su jornada.
     * Solo los trabajadores pueden fichar.
     */
    public boolean puedeFichar(Usuario usuario) {
        validarUsuario(usuario);
        return usuario.getRol() == Rol.TRABAJADOR;
    }

    // -----------------------------
    // CONSULTA DE FICHAJES
    // -----------------------------
    /**
     * Indica si el usuario puede consultar sus propios fichajes.
     */
    public boolean puedeConsultarSusFichajes(Usuario usuario) {
        validarUsuario(usuario);
        return usuario.getRol() == Rol.TRABAJADOR;
    }

    /**
     * Indica si el usuario puede consultar los fichajes de todos los trabajadores.
     */
    public boolean puedeConsultarTodosLosFichajes(Usuario usuario) {
        validarUsuario(usuario);
        return usuario.getRol() == Rol.ADMINISTRADOR
            || usuario.getRol() == Rol.AGENTE;
    }

    // -----------------------------
    // GESTIÓN DE TRABAJADORES
    // -----------------------------
    /**
     * Indica si el usuario puede crear, modificar o desactivar trabajadores.
     */
    public boolean puedeGestionarTrabajadores(Usuario usuario) {
        validarUsuario(usuario);
        return usuario.getRol() == Rol.ADMINISTRADOR;
    }
}

