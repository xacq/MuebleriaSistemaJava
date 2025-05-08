/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelos.Empleados;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {
    public List<Empleados> getAllEmpleados() {
        List<Empleados> empleados = new ArrayList<>();
        String sql = "SELECT * FROM mue_empleados";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Empleados empleado = new Empleados();
                empleado.setId(rs.getInt("emp_id"));
                empleado.setNombre(rs.getString("emp_nombre"));
                empleado.setContrasenia(rs.getString("emp_contrasenia"));
                empleado.setRol(rs.getString("emp_rol"));
                empleado.setActivo(rs.getInt("emp_activo"));
                empleados.add(empleado);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return empleados;
    }

    public boolean addEmpleado(Empleados empleado) {
        String sql = "INSERT INTO mue_empleados (emp_nombre, emp_contrasenia, emp_rol, emp_activo) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, empleado.getNombre());
            pstmt.setString(2, empleado.getContrasenia());
            pstmt.setString(3, empleado.getRol());
            pstmt.setInt(4, empleado.getActivo());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Empleados getEmpleadoById(int id) {
        Empleados empleado = null;
        String sql = "SELECT * FROM mue_empleados WHERE emp_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    empleado = new Empleados();
                    empleado.setId(rs.getInt("emp_id"));
                    empleado.setNombre(rs.getString("emp_nombre"));
                    empleado.setContrasenia(rs.getString("emp_contrasenia"));
                    empleado.setRol(rs.getString("emp_rol"));
                    empleado.setActivo(rs.getInt("emp_activo"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return empleado;
    }

    public boolean updateEmpleado(Empleados empleado) {
        String sql = "UPDATE mue_empleados SET emp_nombre = ?, emp_contrasenia = ?, emp_rol = ?, emp_activo = ? WHERE emp_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, empleado.getNombre());
            pstmt.setString(2, empleado.getContrasenia());
            pstmt.setString(3, empleado.getRol());
            pstmt.setInt(4, empleado.getActivo());
            pstmt.setInt(5, empleado.getId());
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0; // Devuelve true si al menos una fila fue actualizada
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateEstadoEmpleado(int id, int activo) {
        String sql = "UPDATE mue_empleados SET emp_activo = ? WHERE emp_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, activo);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

