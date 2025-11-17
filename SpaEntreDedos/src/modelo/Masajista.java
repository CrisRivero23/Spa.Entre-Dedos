package modelo;

public class Masajista {
    private int id;
    private String nombre;
    private String matricula;
    private String telefono;
    private String especialidad;
    private String estado;

    public Masajista() {}

    public Masajista(int id, String nombre, String matricula, String telefono, String especialidad, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.matricula = matricula;
        this.telefono = telefono;
        this.especialidad = especialidad;
        this.estado = estado;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + especialidad + ")";
    }
}
