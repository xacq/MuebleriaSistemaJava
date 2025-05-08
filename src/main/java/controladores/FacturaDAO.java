/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelos.Facturas;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FacturaDAO {
    public List<Facturas> getAllFacturas() {
        List<Facturas> facturas = new ArrayList<>();
        String sql = "SELECT * FROM mue_facturas";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Facturas factura = new Facturas();
                factura.setId(rs.getInt("fac_id"));
                factura.setNumeroFactura(rs.getString("fac_numero_factura"));
                factura.setFechaFactura(rs.getDate("fac_fecha_factura"));
                factura.setSubtotal(rs.getDouble("fac_subtotal"));
                factura.setTotalIva(rs.getDouble("fac_total_iva"));
                factura.setTotal(rs.getDouble("fac_total"));
                factura.setEstado(rs.getString("fac_estado"));
                factura.setClienteId(rs.getInt("mue_clientes_cli_id"));
                factura.setEmpleadoId(rs.getInt("mue_empleados_emp_id"));
                facturas.add(factura);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return facturas;
    }


    public boolean addFactura(Facturas factura) {
        String sql = "INSERT INTO mue_facturas (fac_numero_factura, fac_fecha_factura, fac_subtotal, fac_total_iva, fac_total, fac_estado, mue_clientes_cli_id, mue_empleados_emp_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, factura.getNumeroFactura());
            pstmt.setDate(2, new java.sql.Date(factura.getFechaFactura().getTime()));
            pstmt.setDouble(3, factura.getSubtotal());
            pstmt.setDouble(4, factura.getTotalIva());
            pstmt.setDouble(5, factura.getTotal());
            pstmt.setString(6, factura.getEstado());
            pstmt.setInt(7, factura.getClienteId());
            pstmt.setInt(8, factura.getEmpleadoId());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows == 0) {
                return false;
            }

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    factura.setId(generatedKeys.getInt(1));
                    return true;
                } else {
                    return false;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean anularFactura(int facturaId) {
    String sql = "UPDATE mue_facturas SET fac_estado = 'N' WHERE fac_id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, facturaId);
        int affectedRows = pstmt.executeUpdate();
        return affectedRows > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
}
