package controladores;

import modelos.Materiales;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaterialDAO {
    public List<Materiales> getAllMateriales() {
        List<Materiales> materiales = new ArrayList<>();
        String sql = "SELECT * FROM mue_materiales";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Materiales material = new Materiales();
                material.setId(rs.getInt("mat_id"));
                material.setNombre(rs.getString("mat_nombre"));
                materiales.add(material);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return materiales;
    }

    public boolean addMaterial(Materiales material) {
        String sql = "INSERT INTO mue_materiales (mat_nombre) VALUES (?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, material.getNombre());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
   public boolean deleteMaterial(int id) {
            String sql = "DELETE FROM mue_materiales WHERE mat_id = ?";
            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setInt(1, id);
                int affectedRows = pstmt.executeUpdate();
                return affectedRows > 0; // Retorna true si al menos una fila fue afectada
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
}