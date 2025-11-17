package modelo;

public class Tratamiento {
    private int id;
    private String nombre;
    private String tipo;
    private int duracionMin;
    private double costo;
    private String estado;

    public Tratamiento() {}

    public Tratamiento(int id, String nombre, String tipo, int duracionMin, double costo, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.duracionMin = duracionMin;
        this.costo = costo;
        this.estado = estado;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public int getDuracionMin() { return duracionMin; }
    public void setDuracionMin(int duracionMin) { this.duracionMin = duracionMin; }
    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + tipo + ")";
    }
}
