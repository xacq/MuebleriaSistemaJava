/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelos.Clientes;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    
    // CREATE
    public boolean addCliente(Clientes cliente) {
        String sql = "INSERT INTO mue_clientes (cli_cedula, cli_nombre, cli_apellido, cli_direccion, cli_telefono, cli_email, cli_activo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getCedula());
            pstmt.setString(2, cliente.getNombre());
            pstmt.setString(3, cliente.getApellido());
            pstmt.setString(4, cliente.getDireccion());
            pstmt.setString(5, cliente.getTelefono());
            pstmt.setString(6, cliente.getEmail());
            pstmt.setBoolean(7, cliente.isActivo());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // READ (ALL)
    public List<Clientes> getAllClientes() {
        List<Clientes> clientes = new ArrayList<>();
        String sql = "SELECT * FROM mue_clientes";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Clientes cliente = new Clientes();
                cliente.setId(rs.getInt("cli_id"));
                cliente.setCedula(rs.getString("cli_cedula"));
                cliente.setNombre(rs.getString("cli_nombre"));
                cliente.setApellido(rs.getString("cli_apellido"));
                cliente.setDireccion(rs.getString("cli_direccion"));
                cliente.setTelefono(rs.getString("cli_telefono"));
                cliente.setEmail(rs.getString("cli_email"));
                cliente.setActivo(rs.getBoolean("cli_activo"));
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clientes;
    }

    // READ (BY ID)
    public Clientes getClienteById(int id) {
        Clientes cliente = null;
        String sql = "SELECT * FROM mue_clientes WHERE cli_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    cliente = new Clientes();
                    cliente.setId(rs.getInt("cli_id"));
                    cliente.setCedula(rs.getString("cli_cedula"));
                    cliente.setNombre(rs.getString("cli_nombre"));
                    cliente.setApellido(rs.getString("cli_apellido"));
                    cliente.setDireccion(rs.getString("cli_direccion"));
                    cliente.setTelefono(rs.getString("cli_telefono"));
                    cliente.setEmail(rs.getString("cli_email"));
                    cliente.setActivo(rs.getBoolean("cli_activo"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cliente;
    }

    // UPDATE
    public boolean updateCliente(Clientes cliente) {
        String sql = "UPDATE mue_clientes SET cli_cedula = ?, cli_nombre = ?, cli_apellido = ?, cli_direccion = ?, cli_telefono = ?, cli_email = ? WHERE cli_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getCedula());
            pstmt.setString(2, cliente.getNombre());
            pstmt.setString(3, cliente.getApellido());
            pstmt.setString(4, cliente.getDireccion());
            pstmt.setString(5, cliente.getTelefono());
            pstmt.setString(6, cliente.getEmail());
            pstmt.setInt(7, cliente.getId());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE (Logical)
    public boolean deactivateCliente(int id) {
        String sql = "UPDATE mue_clientes SET cli_activo = 0 WHERE cli_id = ?";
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
    
    public boolean activateCliente(int id) {
        String sql = "UPDATE mue_clientes SET cli_activo = 1 WHERE cli_id = ?";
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

    
    public List<Clientes> buscarClientesPorCedula(String cedula) {
        List<Clientes> clientes = new ArrayList<>();
        String sql = "SELECT * FROM mue_clientes WHERE cli_cedula LIKE ?"; // Usar LIKE para búsquedas parciales
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + cedula + "%"); // Agregar comodines para buscar coincidencias parciales
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Clientes cliente = new Clientes();
                    cliente.setId(rs.getInt("cli_id"));
                    cliente.setCedula(rs.getString("cli_cedula"));
                    cliente.setNombre(rs.getString("cli_nombre"));
                    cliente.setApellido(rs.getString("cli_apellido"));
                    cliente.setDireccion(rs.getString("cli_direccion"));
                    cliente.setTelefono(rs.getString("cli_telefono"));
                    cliente.setEmail(rs.getString("cli_email"));
                    cliente.setActivo(rs.getBoolean("cli_activo"));
                    clientes.add(cliente);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clientes;
    }

    public Clientes getClienteByCedula(String cedula) {
        Clientes cliente = null;
        String sql = "SELECT * FROM mue_clientes WHERE cli_cedula = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cedula);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    cliente = new Clientes();
                    cliente.setId(rs.getInt("cli_id"));
                    cliente.setCedula(rs.getString("cli_cedula"));
                    cliente.setNombre(rs.getString("cli_nombre"));
                    cliente.setApellido(rs.getString("cli_apellido"));
                    cliente.setDireccion(rs.getString("cli_direccion"));
                    cliente.setTelefono(rs.getString("cli_telefono"));
                    cliente.setEmail(rs.getString("cli_email"));
                    cliente.setActivo(rs.getBoolean("cli_activo"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cliente;
    }
}