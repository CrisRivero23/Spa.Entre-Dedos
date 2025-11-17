package persistencia;

import modelo.Masajista;
import util.conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MasajistaData {

    public MasajistaData() {}

 
    public Masajista insertar(Masajista m) {
        String sql = "INSERT INTO masajista (nombre, matricula, telefono, especialidad, estado) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getNombre());
            ps.setString(2, m.getMatricula());
            ps.setString(3, m.getTelefono());
            ps.setString(4, m.getEspecialidad());
            ps.setBoolean(5, true); 

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    m.setId(rs.getInt(1));
                }
            }
            return m;

        } catch (SQLException ex) {
            throw new RuntimeException("Error insertando masajista: " + ex.getMessage(), ex);
        }
    }

   
    public void bajaLogica(int id) {
        String sql = "UPDATE masajista SET estado = 0 WHERE idMasajista = ?";
        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException("Error en baja lógica: " + ex.getMessage(), ex);
        }
    }

   
    public List<Masajista> listarActivos() {
        List<Masajista> lista = new ArrayList<>();
        String sql = "SELECT * FROM masajista WHERE estado = 1 ORDER BY nombre";

        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Masajista m = new Masajista();
                m.setId(rs.getInt("idMasajista"));
                m.setNombre(rs.getString("nombre"));
                m.setMatricula(rs.getString("matricula"));
                m.setTelefono(rs.getString("telefono"));
                m.setEspecialidad(rs.getString("especialidad"));
                m.setEstado("Activo");
                lista.add(m);
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Error listando masajistas: " + ex.getMessage(), ex);
        }
        return lista;
    }
}
