package modelo;

public class Consultorio {
    private int idConsultorio;
    private String nombre;
    private int capacidad;
    private boolean estado;

    
    public Consultorio() {}

    
    public Consultorio(int idConsultorio, String nombre, int capacidad, boolean estado) {
        this.idConsultorio = idConsultorio;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.estado = estado;
    }

    
    public int getIdConsultorio() {
        return idConsultorio;
    }

    public void setIdConsultorio(int idConsultorio) {
        this.idConsultorio = idConsultorio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return nombre + " (Capacidad: " + capacidad + ")";
    }
}
