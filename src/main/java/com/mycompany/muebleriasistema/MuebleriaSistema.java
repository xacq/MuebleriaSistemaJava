
package com.mycompany.muebleriasistema;

import controladores.ClienteDAO;
import modelos.Clientes;
import vistas.Login;

public class MuebleriaSistema {

    public static void main(String[] args) {
        
        new Login().setVisible(true);
        
        
        /*ClienteDAO clienteDAO = new ClienteDAO();

        // Prueba de agregar cliente
        Cliente cliente = new Cliente();
        cliente."1234567890");
        cliente.setNombre("Juan");
        cliente.setApellido("Pérez");
        cliente.setDireccion("Calle 123");
        cliente.setTelefono("0987654321");
        cliente.setEmail("juan.perez@example.com");
        cliente.setActivo(true);

        if (clienteDAO.addCliente(cliente)) {
            System.out.println("Cliente agregado correctamente.");
        } else {
            System.out.println("Error al agregar cliente.");
        }

        // Prueba de listar clientes
        clienteDAO.getAllClientes().forEach(c -> System.out.println(c.getNombre()));*/
    }
}
