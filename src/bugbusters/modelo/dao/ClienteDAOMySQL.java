package bugbusters.modelo.dao;

import bugbusters.modelo.Cliente;
import bugbusters.modelo.ClienteEstandar;
import bugbusters.modelo.ClientePremium;
import bugbusters.modelo.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOMySQL implements ClienteDAO {

    @Override
    public void insertar(Cliente cliente) {
        String sql = "INSERT INTO clientes (email, nombre, domicilio, nif, tipo_cliente) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getEmail());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getDomicilio());
            ps.setString(4, cliente.getNif());
            ps.setString(5, cliente.getTipoCliente());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al insertar cliente: " + e.getMessage());
        }
    }

    @Override
    public Cliente buscarPorEmail(String email) {
        String sql = "SELECT * FROM clientes WHERE email = ?";
        Cliente cliente = null;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int idCliente = rs.getInt("id_cliente");
                String nombre = rs.getString("nombre");
                String domicilio = rs.getString("domicilio");
                String nif = rs.getString("nif");
                String tipoCliente = rs.getString("tipo_cliente");

                if (tipoCliente.equalsIgnoreCase("PREMIUM")) {
                    cliente = new ClientePremium(idCliente, email, nombre, domicilio, nif);
                } else {
                    cliente = new ClienteEstandar(idCliente, email, nombre, domicilio, nif);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar cliente por email: " + e.getMessage());
        }

        return cliente;
    }

    @Override
    public List<Cliente> obtenerTodos() {
        String sql = "SELECT * FROM clientes";
        List<Cliente> clientes = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int idCliente = rs.getInt("id_cliente");
                String email = rs.getString("email");
                String nombre = rs.getString("nombre");
                String domicilio = rs.getString("domicilio");
                String nif = rs.getString("nif");
                String tipoCliente = rs.getString("tipo_cliente");

                Cliente cliente;

                if (tipoCliente.equalsIgnoreCase("PREMIUM")) {
                    cliente = new ClientePremium(idCliente, email, nombre, domicilio, nif);
                } else {
                    cliente = new ClienteEstandar(idCliente, email, nombre, domicilio, nif);
                }

                clientes.add(cliente);
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener todos los clientes: " + e.getMessage());
        }

        return clientes;
    }

    @Override
    public void actualizar(Cliente cliente) {
        String sql = "UPDATE clientes SET nombre = ?, domicilio = ?, nif = ?, tipo_cliente = ? WHERE email = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getDomicilio());
            ps.setString(3, cliente.getNif());
            ps.setString(4, cliente.getTipoCliente());
            ps.setString(5, cliente.getEmail());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String email) {
        String sql = "DELETE FROM clientes WHERE email = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente: " + e.getMessage());
        }
    }
}