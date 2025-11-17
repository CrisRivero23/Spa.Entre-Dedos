package modelo;

import java.time.LocalDate;

public class DiaDeSpa {
    private int idDia;
    private LocalDate fecha;
    private String descripcion;
    private boolean estado;

  
    public DiaDeSpa() {}

  
    public DiaDeSpa(int idDia, LocalDate fecha, String descripcion, boolean estado) {
        this.idDia = idDia;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.estado = estado;
    }

   
    public int getIdDia() {
        return idDia;
    }

    public void setIdDia(int idDia) {
        this.idDia = idDia;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Día " + fecha + " - " + descripcion;
    }
}
