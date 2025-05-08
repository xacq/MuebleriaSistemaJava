/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelos.Proveedores;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO {
    public List<Proveedores> getAllProveedores() {
        List<Proveedores> proveedores = new ArrayList<>();
        String sql = "SELECT * FROM mue_proveedores";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Proveedores proveedor = new Proveedores();
                proveedor.setId(rs.getInt("prov_id"));
                proveedor.setNombre(rs.getString("prov_nombre"));
                proveedor.setDireccion(rs.getString("prov_direccion"));
                proveedor.setTelefono(rs.getString("prov_telefono"));
                proveedor.setEmail(rs.getString("prov_email"));
                proveedores.add(proveedor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return proveedores;
    }

    public boolean addProveedor(Proveedores proveedor) {
        String sql = "INSERT INTO mue_proveedores (prov_nombre, prov_direccion, prov_telefono, prov_email) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, proveedor.getNombre());
            pstmt.setString(2, proveedor.getDireccion());
            pstmt.setString(3, proveedor.getTelefono());
            pstmt.setString(4, proveedor.getEmail());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
        public Proveedores getProveedorById(int id) {
        Proveedores proveedor = null;
        String sql = "SELECT * FROM mue_proveedores WHERE prov_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    proveedor = new Proveedores();
                    proveedor.setId(rs.getInt("prov_id"));
                    proveedor.setNombre(rs.getString("prov_nombre"));
                    proveedor.setDireccion(rs.getString("prov_direccion"));
                    proveedor.setTelefono(rs.getString("prov_telefono"));
                    proveedor.setEmail(rs.getString("prov_email"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return proveedor;
    }
        
     public boolean updateProveedor(Proveedores proveedor) {
        String sql = "UPDATE mue_proveedores SET prov_nombre = ?, prov_direccion = ?, prov_telefono = ?, prov_email = ? WHERE prov_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, proveedor.getNombre());
            pstmt.setString(2, proveedor.getDireccion());
            pstmt.setString(3, proveedor.getTelefono());
            pstmt.setString(4, proveedor.getEmail());
            pstmt.setInt(5, proveedor.getId());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
