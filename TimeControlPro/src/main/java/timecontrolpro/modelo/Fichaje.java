package timecontrolpro.modelo;

import java.time.LocalDateTime;

public class Fichaje {

    private int idRegistro;
    private int idTrabajador;
    private TipoFichaje tipo;
    private LocalDateTime fechaHora;

    
    public Fichaje() {
    }

   
    public Fichaje(int idRegistro, int idTrabajador, TipoFichaje tipo, LocalDateTime fechaHora) {
        this.idRegistro = idRegistro;
        this.idTrabajador = idTrabajador;
        this.tipo = tipo;
        this.fechaHora = fechaHora;
    }

    
    public Fichaje(int idTrabajador, TipoFichaje tipo, LocalDateTime fechaHora) {
        this.idTrabajador = idTrabajador;
        this.tipo = tipo;
        this.fechaHora = fechaHora;
    }

    

    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public int getIdTrabajador() {
        return idTrabajador;
    }

    public void setIdTrabajador(int idTrabajador) {
        this.idTrabajador = idTrabajador;
    }

    public TipoFichaje getTipo() {
        return tipo;
    }

    public void setTipo(TipoFichaje tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

   
    @Override
    public String toString() {
        return "Fichaje{" +
                "idRegistro=" + idRegistro +
                ", idTrabajador=" + idTrabajador +
                ", tipo=" + tipo +
                ", fechaHora=" + fechaHora +
                '}';
    }
}