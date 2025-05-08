/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelos.Productos;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public boolean addProducto(Productos producto) {
        String sql = "INSERT INTO mue_productos (pro_nombre, pro_alto, pro_ancho, pro_profundidad, pro_precio, pro_stock_disponible, pro_iva, pro_activo, mue_materiales_mat_id, mue_categorias_cat_id, mue_proveedores_pro_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, producto.getNombre());
            pstmt.setDouble(2, producto.getAlto());
            pstmt.setDouble(3, producto.getAncho());
            pstmt.setDouble(4, producto.getProfundidad());
            pstmt.setDouble(5, producto.getPrecio());
            pstmt.setInt(6, producto.getStockDisponible());
            pstmt.setDouble(7, producto.getIva());
            pstmt.setInt(8, producto.getActivo());
            pstmt.setInt(9, producto.getMaterialId());
            pstmt.setInt(10, producto.getCategoriaId());
            pstmt.setInt(11, producto.getProveedorId());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // READ (ALL)
    public List<Productos> getAllProductos() {
        List<Productos> productos = new ArrayList<>();
        String sql = "SELECT * FROM mue_productos";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Productos producto = new Productos();
                producto.setId(rs.getInt("pro_id"));
                producto.setNombre(rs.getString("pro_nombre"));
                producto.setAlto(rs.getDouble("pro_alto"));
                producto.setAncho(rs.getDouble("pro_ancho"));
                producto.setProfundidad(rs.getDouble("pro_profundidad"));
                producto.setPrecio(rs.getDouble("pro_precio"));
                producto.setStockDisponible(rs.getInt("pro_stock_disponible"));
                producto.setIva(rs.getDouble("pro_iva"));
                producto.setActivo(rs.getInt("pro_activo"));
                producto.setMaterialId(rs.getInt("mue_materiales_mat_id"));
                producto.setCategoriaId(rs.getInt("mue_categorias_cat_id"));
                producto.setCategoriaId(rs.getInt("mue_proveedores_pro_id"));
                productos.add(producto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }

    // UPDATE
    public boolean updateProducto(Productos producto) {
        String sql = "UPDATE mue_productos SET pro_nombre = ?, pro_alto = ?, pro_ancho = ?, pro_profundidad = ?, pro_precio = ?, pro_stock_disponible = ?, pro_iva = ?, pro_activo = ?, mue_materiales_mat_id = ?, mue_categorias_cat_id = ?, mue_proveedores_pro_id = ? WHERE pro_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, producto.getNombre());
            pstmt.setDouble(2, producto.getAlto());
            pstmt.setDouble(3, producto.getAncho());
            pstmt.setDouble(4, producto.getProfundidad());
            pstmt.setDouble(5, producto.getPrecio());
            pstmt.setInt(6, producto.getStockDisponible());
            pstmt.setDouble(7, producto.getIva());
            pstmt.setInt(8, producto.getActivo());
            pstmt.setInt(9, producto.getMaterialId());
            pstmt.setInt(10, producto.getCategoriaId());
            pstmt.setInt(11, producto.getProveedorId());
            pstmt.setInt(12, producto.getId());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE (Logical)
    public boolean deactivateProducto(int id) {
        String sql = "UPDATE mue_productos SET pro_activo = 0 WHERE pro_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
       public Productos getProductoById(int id) {
        Productos producto = null;
        String sql = "SELECT * FROM mue_productos WHERE pro_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    producto = new Productos();
                    producto.setId(rs.getInt("pro_id"));
                    producto.setNombre(rs.getString("pro_nombre"));
                    producto.setAlto(rs.getDouble("pro_alto"));
                    producto.setAncho(rs.getDouble("pro_ancho"));
                    producto.setProfundidad(rs.getDouble("pro_profundidad"));
                    producto.setPrecio(rs.getDouble("pro_precio"));
                    producto.setStockDisponible(rs.getInt("pro_stock_disponible"));
                    producto.setIva(rs.getDouble("pro_iva"));
                    producto.setActivo(rs.getInt("pro_activo"));
                    producto.setMaterialId(rs.getInt("mue_materiales_mat_id"));
                    producto.setCategoriaId(rs.getInt("mue_categorias_cat_id"));
                     producto.setProveedorId(rs.getInt("mue_proveedores_pro_id"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return producto;
    }
       
    public boolean actualizarStock(int productoId, int cantidadVendida) {
        String sql = "UPDATE mue_productos SET pro_stock_disponible = pro_stock_disponible - ? WHERE pro_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cantidadVendida);
            pstmt.setInt(2, productoId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean aumentarStock(int productoId, int cantidad) {
        String sql = "UPDATE mue_productos SET pro_stock_disponible = pro_stock_disponible + ? WHERE pro_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cantidad);
            pstmt.setInt(2, productoId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean anularFactura(int facturaId) {
        String sql = "UPDATE mue_facturas SET fac_estado = 'ANULADA' WHERE fac_id = ?";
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