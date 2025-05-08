/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelos.DetalleFacturas;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleFacturaDAO {
    public List<DetalleFacturas> getAllDetallesFactura(int facturaId) {
        List<DetalleFacturas> detalles = new ArrayList<>();
        String sql = "SELECT * FROM mue_detalles_facturas WHERE mue_facturas_fac_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, facturaId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    DetalleFacturas detalle = new DetalleFacturas();
                    detalle.setId(rs.getInt("det_id"));
                    detalle.setCantidad(rs.getInt("det_cantidad"));
                    detalle.setPrecioUnitario(rs.getDouble("det_precio_unitario"));
                    detalle.setSubtotalProducto(rs.getDouble("det_subtotal_producto"));
                    detalle.setValorIvaProducto(rs.getDouble("det_valor_iva_producto"));
                    detalle.setTotalProducto(rs.getDouble("det_total_producto"));
                    detalle.setProductoId(rs.getInt("mue_productos_pro_id"));
                    detalle.setFacturaId(rs.getInt("mue_facturas_fac_id"));
                    detalles.add(detalle);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return detalles;
    }

    public boolean addDetalleFactura(DetalleFacturas detalle) {
        String sql = "INSERT INTO mue_detalles_facturas (det_cantidad, det_precio_unitario, det_subtotal_producto, det_valor_iva_producto, det_total_producto, mue_productos_pro_id, mue_facturas_fac_id) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, detalle.getCantidad());
            pstmt.setDouble(2, detalle.getPrecioUnitario());
            pstmt.setDouble(3, detalle.getSubtotalProducto());
            pstmt.setDouble(4, detalle.getValorIvaProducto());
            pstmt.setDouble(5, detalle.getTotalProducto());
            pstmt.setInt(6, detalle.getProductoId());
            pstmt.setInt(7, detalle.getFacturaId());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

