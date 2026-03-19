package bugbusters.modelo.dao;

import bugbusters.modelo.Articulo;
import bugbusters.modelo.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArticuloDAOMySQL implements ArticuloDAO {

    @Override
    public void insertar(Articulo articulo) {
        String sql = "INSERT INTO articulos (codigo, descripcion, precio_venta, gastos_envio, tiempo_preparacion) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, articulo.getCodigo());
            ps.setString(2, articulo.getDescripcion());
            ps.setDouble(3, articulo.getPrecioVenta());
            ps.setDouble(4, articulo.getGastosEnvio());
            ps.setInt(5, articulo.getTiempoPreparacion());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al insertar articulo: " + e.getMessage());
        }
    }

    @Override
    public Articulo buscarPorCodigo(String codigo) {
        String sql = "SELECT * FROM articulos WHERE codigo = ?";
        Articulo articulo = null;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int idArticulo = rs.getInt("id_articulo");
                String descripcion = rs.getString("descripcion");
                double precioVenta = rs.getDouble("precio_venta");
                double gastosEnvio = rs.getDouble("gastos_envio");
                int tiempoPreparacion = rs.getInt("tiempo_preparacion");

                articulo = new Articulo(idArticulo, codigo, descripcion, precioVenta, gastosEnvio, tiempoPreparacion);
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar articulo por codigo: " + e.getMessage());
        }

        return articulo;
    }

    @Override
    public List<Articulo> obtenerTodos() {
        String sql = "SELECT * FROM articulos";
        List<Articulo> articulos = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int idArticulo = rs.getInt("id_articulo");
                String codigo = rs.getString("codigo");
                String descripcion = rs.getString("descripcion");
                double precioVenta = rs.getDouble("precio_venta");
                double gastosEnvio = rs.getDouble("gastos_envio");
                int tiempoPreparacion = rs.getInt("tiempo_preparacion");

                Articulo articulo = new Articulo(
                        idArticulo, codigo, descripcion, precioVenta, gastosEnvio, tiempoPreparacion
                );

                articulos.add(articulo);
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener todos los articulos: " + e.getMessage());
        }

        return articulos;
    }

    @Override
    public void actualizar(Articulo articulo) {
        String sql = "UPDATE articulos SET descripcion = ?, precio_venta = ?, gastos_envio = ?, tiempo_preparacion = ? WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, articulo.getDescripcion());
            ps.setDouble(2, articulo.getPrecioVenta());
            ps.setDouble(3, articulo.getGastosEnvio());
            ps.setInt(4, articulo.getTiempoPreparacion());
            ps.setString(5, articulo.getCodigo());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar articulo: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String codigo) {
        String sql = "DELETE FROM articulos WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar articulo: " + e.getMessage());
        }
    }
}