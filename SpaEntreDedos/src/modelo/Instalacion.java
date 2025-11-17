package modelo;

public class Instalacion {
    private int idInstalacion;
    private String nombre;
    private String descripcion;
    private boolean estado;


    public Instalacion() {}

   
    public Instalacion(int idInstalacion, String nombre, String descripcion, boolean estado) {
        this.idInstalacion = idInstalacion;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
    }

   
    public int getIdInstalacion() {
        return idInstalacion;
    }

    public void setIdInstalacion(int idInstalacion) {
        this.idInstalacion = idInstalacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
        return nombre + " - " + descripcion;
    }
}
