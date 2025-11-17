package modelo;

import java.time.LocalDateTime;

public class SesionTurno {
    private int id;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private Integer idConsultorio;
    private Integer idMasajista;
    private Integer idCliente;
    private Integer idDia;
    private String estado;

    public SesionTurno() {}

    public SesionTurno(int id, LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin, Integer idConsultorio, Integer idMasajista, Integer idCliente, Integer idDia, String estado) {
        this.id = id;
        this.fechaHoraInicio = fechaHoraInicio;
        this.fechaHoraFin = fechaHoraFin;
        this.idConsultorio = idConsultorio;
        this.idMasajista = idMasajista;
        this.idCliente = idCliente;
        this.idDia = idDia;
        this.estado = estado;
    }

   
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDateTime getFechaHoraInicio() { return fechaHoraInicio; }
    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) { this.fechaHoraInicio = fechaHoraInicio; }
    public LocalDateTime getFechaHoraFin() { return fechaHoraFin; }
    public void setFechaHoraFin(LocalDateTime fechaHoraFin) { this.fechaHoraFin = fechaHoraFin; }
    public Integer getIdConsultorio() { return idConsultorio; }
    public void setIdConsultorio(Integer idConsultorio) { this.idConsultorio = idConsultorio; }
    public Integer getIdMasajista() { return idMasajista; }
    public void setIdMasajista(Integer idMasajista) { this.idMasajista = idMasajista; }
    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }
    public Integer getIdDia() { return idDia; }
    public void setIdDia(Integer idDia) { this.idDia = idDia; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Sesion " + id + " - ClienteId:" + idCliente + " MasajistaId:" + idMasajista + " Inicio:" + fechaHoraInicio;
    }
}
