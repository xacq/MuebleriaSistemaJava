/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelos.Compras;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {
    public List<Compras> getAllCompras() {
        List<Compras> compras = new ArrayList<>();
        String sql = "SELECT * FROM mue_compras";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Compras compra = new Compras();
                compra.setId(rs.getInt("com_id"));
                compra.setNumeroFacturaProveedor(rs.getString("com_numero_factura_proveedor"));
                compra.setFechaFacturaProveedor(rs.getDate("com_fecha_factura_proveedor"));
                compra.setTotalCompra(rs.getDouble("com_total_compra"));
                compra.setProveedorId(rs.getInt("mue_proveedores_prov_id"));
                compras.add(compra);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return compras;
    }

    public boolean addCompra(Compras compra) {
        String sql = "INSERT INTO mue_compras (com_numero_factura_proveedor, com_fecha_factura_proveedor, com_total_compra, mue_proveedores_prov_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, compra.getNumeroFacturaProveedor());
            pstmt.setDate(2, new java.sql.Date(compra.getFechaFacturaProveedor().getTime()));
            pstmt.setDouble(3, compra.getTotalCompra());
            pstmt.setInt(4, compra.getProveedorId());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
