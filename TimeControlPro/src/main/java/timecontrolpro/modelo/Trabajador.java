package timecontrolpro.modelo;

import java.time.LocalDate;

/**
* Representa a un trabajador de la empresa.
* Implementa borrado lógico mediante el campo 'activo',
* en cumplimiento de criterios legales de conservación de datos.
*/
public class Trabajador {

    private int idTrabajador;
    private int idUsuario;
    private String nombre;
    private String apellidos;
    private String dni;
    private LocalDate fechaAlta;
    private boolean activo;

    // -----------------------------
    // CONSTRUCTORES
    // -----------------------------

    public Trabajador() {
    }

    public Trabajador(int idTrabajador, int idUsuario, String nombre, String apellidos,
                      String dni, LocalDate fechaAlta, boolean activo) {
        this.idTrabajador = idTrabajador;
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.fechaAlta = fechaAlta;
        this.activo = activo;
    }

    public Trabajador(int idUsuario, String nombre, String apellidos,
                      String dni, LocalDate fechaAlta) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.fechaAlta = fechaAlta;
        this.activo = true; // Por defecto, un trabajador nuevo está activo
    }

    // -----------------------------
    // GETTERS Y SETTERS
    // -----------------------------

    public int getIdTrabajador() {
        return idTrabajador;
    }

    public void setIdTrabajador(int idTrabajador) {
        this.idTrabajador = idTrabajador;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // -----------------------------
    // toString
    // -----------------------------

    @Override
    public String toString() {
        return "Trabajador{" +
                "idTrabajador=" + idTrabajador +
                ", idUsuario=" + idUsuario +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", dni='" + dni + '\'' +
                ", fechaAlta=" + fechaAlta +
                ", activo=" + activo +
                '}';
    }
}
