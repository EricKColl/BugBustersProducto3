package bugbusters.modelo.dao;

import bugbusters.modelo.*;
import bugbusters.modelo.util.ConexionBD;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAOMySQL implements PedidoDAO {

    @Override
    public void insertar(Pedido pedido) {
        String sql = "INSERT INTO pedidos (id_cliente, id_articulo, cantidad, fecha_hora, estado) VALUES (?, ?, ?, ?, ?)";

        Connection conexion = null;

        try {
            conexion = ConexionBD.obtenerConexion();
            conexion.setAutoCommit(false);

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, pedido.getCliente().getIdCliente());
            ps.setInt(2, pedido.getArticulo().getIdArticulo());
            ps.setInt(3, pedido.getCantidad());
            ps.setTimestamp(4, Timestamp.valueOf(pedido.getFechaHora()));
            ps.setString(5, pedido.getEstado());

            ps.executeUpdate();
            conexion.commit();

            System.out.println("Pedido insertado con transacción.");

        } catch (SQLException e) {
            try {
                if (conexion != null) conexion.rollback();
            } catch (SQLException ex) {
                System.out.println("Error en rollback: " + ex.getMessage());
            }
            System.out.println("Error en transacción: " + e.getMessage());
        } finally {
            try {
                if (conexion != null) {
                    conexion.setAutoCommit(true);
                    conexion.close();
                }
            } catch (SQLException e) {
                System.out.println("Error cerrando conexión: " + e.getMessage());
            }
        }
    }

    @Override
    public Pedido buscarPorId(int idPedido) {
        String sql = "SELECT p.*, c.*, a.* FROM pedidos p " +
                "JOIN clientes c ON p.id_cliente = c.id_cliente " +
                "JOIN articulos a ON p.id_articulo = a.id_articulo " +
                "WHERE p.id_pedido = ?";

        Pedido pedido = null;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idPedido);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                pedido = construirPedido(rs);
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar pedido: " + e.getMessage());
        }

        return pedido;
    }

    @Override
    public List<Pedido> obtenerTodos() {
        String sql = "SELECT p.*, c.*, a.* FROM pedidos p " +
                "JOIN clientes c ON p.id_cliente = c.id_cliente " +
                "JOIN articulos a ON p.id_articulo = a.id_articulo";

        List<Pedido> pedidos = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                pedidos.add(construirPedido(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener pedidos: " + e.getMessage());
        }

        return pedidos;
    }

    @Override
    public List<Pedido> obtenerPedidosPendientes() {
        return filtrarPorEstado("PENDIENTE");
    }

    @Override
    public List<Pedido> obtenerPedidosEnviados() {
        return filtrarPorEstado("ENVIADO");
    }

    @Override
    public List<Pedido> obtenerPedidosPendientesCliente(String email) {
        return filtrarPorClienteYEstado(email, "PENDIENTE");
    }

    @Override
    public List<Pedido> obtenerPedidosEnviadosCliente(String email) {
        return filtrarPorClienteYEstado(email, "ENVIADO");
    }

    @Override
    public void eliminar(int idPedido) {
        String sql = "DELETE FROM pedidos WHERE id_pedido = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idPedido);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar pedido: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Pedido pedido) {
        String sql = "UPDATE pedidos SET estado = ? WHERE id_pedido = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, pedido.getEstado());
            ps.setInt(2, pedido.getIdPedido());

            ps.executeUpdate();

            System.out.println("✔ Estado del pedido actualizado.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar pedido: " + e.getMessage());
        }
    }

    // AUX

    private Pedido construirPedido(ResultSet rs) throws SQLException {
        Cliente cliente = construirCliente(rs);
        Articulo articulo = construirArticulo(rs);

        Pedido pedido = new Pedido(
                rs.getInt("id_pedido"),
                cliente,
                articulo,
                rs.getInt("cantidad"),
                rs.getTimestamp("fecha_hora").toLocalDateTime()
        );

        pedido.setEstado(rs.getString("estado"));

        return pedido;
    }

    private Cliente construirCliente(ResultSet rs) throws SQLException {
        if (rs.getString("tipo_cliente").equalsIgnoreCase("PREMIUM")) {
            return new ClientePremium(
                    rs.getInt("id_cliente"),
                    rs.getString("email"),
                    rs.getString("nombre"),
                    rs.getString("domicilio"),
                    rs.getString("nif")
            );
        } else {
            return new ClienteEstandar(
                    rs.getInt("id_cliente"),
                    rs.getString("email"),
                    rs.getString("nombre"),
                    rs.getString("domicilio"),
                    rs.getString("nif")
            );
        }
    }

    private Articulo construirArticulo(ResultSet rs) throws SQLException {
        return new Articulo(
                rs.getInt("id_articulo"),
                rs.getString("codigo"),
                rs.getString("descripcion"),
                rs.getDouble("precio_venta"),
                rs.getDouble("gastos_envio"),
                rs.getInt("tiempo_preparacion")
        );
    }

    private List<Pedido> filtrarPorEstado(String estado) {
        List<Pedido> lista = new ArrayList<>();
        for (Pedido p : obtenerTodos()) {
            if (p.getEstado().equalsIgnoreCase(estado)) lista.add(p);
        }
        return lista;
    }

    private List<Pedido> filtrarPorClienteYEstado(String email, String estado) {
        List<Pedido> lista = new ArrayList<>();
        for (Pedido p : obtenerTodos()) {
            if (p.getCliente().getEmail().equalsIgnoreCase(email)
                    && p.getEstado().equalsIgnoreCase(estado)) {
                lista.add(p);
            }
        }
        return lista;
    }
}