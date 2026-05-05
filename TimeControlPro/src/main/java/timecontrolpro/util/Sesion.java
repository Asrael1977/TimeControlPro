package timecontrolpro.util;

import timecontrolpro.modelo.Usuario;

/**
* Clase de contexto de sesión.
* Almacena el usuario autenticado durante la ejecución de la aplicación.
*/
public class Sesion {

    private static Usuario usuarioActual;

    private Sesion() {
    }

    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public static void setUsuarioActual(Usuario usuario) {
        usuarioActual = usuario;
    }

    public static void cerrarSesion() {
        usuarioActual = null;
    }
}
