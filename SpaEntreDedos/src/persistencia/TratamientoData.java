package persistencia;

import modelo.Tratamiento;
import util.conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TratamientoData {

    public TratamientoData() {}

    public Tratamiento insertar(Tratamiento t) {
        String sql = "INSERT INTO Tratamiento (nombre, tipo, duracion_min, costo, estado) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, t.getNombre());
            ps.setString(2, t.getTipo());
            ps.setInt(3, t.getDuracionMin());
            ps.setDouble(4, t.getCosto());
            ps.setString(5, t.getEstado() == null ? "activo" : t.getEstado());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) t.setId(rs.getInt(1));
            }
            return t;
        } catch (SQLException ex) {
            throw new RuntimeException("Error insertando tratamiento: " + ex.getMessage(), ex);
        }
    }

    public void actualizar(Tratamiento t) {
        String sql = "UPDATE Tratamiento SET nombre=?, tipo=?, duracion_min=?, costo=?, estado=? WHERE id_tratamiento=?";
        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getNombre());
            ps.setString(2, t.getTipo());
            ps.setInt(3, t.getDuracionMin());
            ps.setDouble(4, t.getCosto());
            ps.setString(5, t.getEstado());
            ps.setInt(6, t.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Error actualizando tratamiento: " + ex.getMessage(), ex);
        }
    }

    public void bajaLogica(int id) {
        String sql = "UPDATE Tratamiento SET estado = 'inactivo' WHERE id_tratamiento = ?";
        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Error en baja lógica tratamiento: " + ex.getMessage(), ex);
        }
    }

    public List<Tratamiento> listarActivos() {
        List<Tratamiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM Tratamiento WHERE estado = 'activo' ORDER BY nombre";
        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Tratamiento t = new Tratamiento();
                t.setId(rs.getInt("id_tratamiento"));
                t.setNombre(rs.getString("nombre"));
                t.setTipo(rs.getString("tipo"));
                t.setDuracionMin(rs.getInt("duracion_min"));
                t.setCosto(rs.getDouble("costo"));
                t.setEstado(rs.getString("estado"));
                lista.add(t);
            }
            return lista;
        } catch (SQLException ex) {
            throw new RuntimeException("Error listando tratamientos: " + ex.getMessage(), ex);
        }
    }
}
