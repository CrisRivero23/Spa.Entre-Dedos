package persistencia;

import modelo.SesionTurno;
import util.conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SesionData {

    public SesionData() {}

    public SesionTurno insertar(SesionTurno s) {
        String sql = "INSERT INTO sesion_turno (idCliente, idMasajista, id_tratamiento, idConsultorio, fecha_hora_inicio, fecha_hora_fin, estado) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            
            ps.setInt(1, s.getIdCliente());
            ps.setInt(2, s.getIdMasajista());
            ps.setInt(3, 1);
            ps.setInt(4, s.getIdConsultorio());
            ps.setTimestamp(5, Timestamp.valueOf(s.getFechaHoraInicio()));
            ps.setTimestamp(6, Timestamp.valueOf(s.getFechaHoraFin()));
            ps.setString(7, s.getEstado() == null ? "programada" : s.getEstado());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) s.setId(rs.getInt(1));
            }

            return s;

        } catch (SQLException ex) {
            throw new RuntimeException("⚠️ Error insertando sesión: " + ex.getMessage(), ex);
        }
    }

    public List<SesionTurno> listarTodos() {
        List<SesionTurno> lista = new ArrayList<>();
        String sql = "SELECT * FROM sesion_turno ORDER BY fecha_hora_inicio";

        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SesionTurno s = new SesionTurno();
                s.setId(rs.getInt("idSesion"));
                s.setIdCliente(rs.getInt("idCliente"));
                s.setIdMasajista(rs.getInt("idMasajista"));
                s.setIdConsultorio(rs.getInt("idConsultorio"));
                s.setFechaHoraInicio(rs.getTimestamp("fecha_hora_inicio").toLocalDateTime());
                s.setFechaHoraFin(rs.getTimestamp("fecha_hora_fin").toLocalDateTime());
                s.setEstado(rs.getString("estado"));
                lista.add(s);
            }

        } catch (SQLException ex) {
            throw new RuntimeException("⚠️ Error listando sesiones: " + ex.getMessage(), ex);
        }

        return lista;
    }
}
