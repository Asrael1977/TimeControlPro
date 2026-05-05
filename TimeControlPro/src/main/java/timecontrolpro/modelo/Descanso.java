package timecontrolpro.modelo;

import java.time.LocalDateTime;

public class Descanso {

    private int idDescanso;
    private int idTrabajador;
    private TipoDescanso tipo;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;

    
    public Descanso() {
    }

    
    public Descanso(int idDescanso, int idTrabajador, TipoDescanso tipo, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        this.idDescanso = idDescanso;
        this.idTrabajador = idTrabajador;
        this.tipo = tipo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

   
    public Descanso(int idTrabajador, TipoDescanso tipo, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        this.idTrabajador = idTrabajador;
        this.tipo = tipo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

   

    public int getIdDescanso() {
        return idDescanso;
    }

    public void setIdDescanso(int idDescanso) {
        this.idDescanso = idDescanso;
    }

    public int getIdTrabajador() {
        return idTrabajador;
    }

    public void setIdTrabajador(int idTrabajador) {
        this.idTrabajador = idTrabajador;
    }

    public TipoDescanso getTipo() {
        return tipo;
    }

    public void setTipo(TipoDescanso tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    @Override
    public String toString() {
        return "Descanso{" +
                "idDescanso=" + idDescanso +
                ", idTrabajador=" + idTrabajador +
                ", tipo=" + tipo +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                '}';
    }
}