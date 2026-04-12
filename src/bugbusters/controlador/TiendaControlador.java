package bugbusters.controlador;

import bugbusters.modelo.Articulo;
import bugbusters.modelo.Cliente;
import bugbusters.modelo.ClienteEstandar;
import bugbusters.modelo.ClientePremium;
import bugbusters.modelo.Pedido;
import bugbusters.modelo.dao.ArticuloDAO;
import bugbusters.modelo.dao.ClienteDAO;
import bugbusters.modelo.dao.PedidoDAO;
import bugbusters.modelo.factory.DAOFactory;

import java.time.LocalDateTime;
import java.util.List;

public class TiendaControlador {

    private final ClienteDAO clienteDAO;
    private final ArticuloDAO articuloDAO;
    private final PedidoDAO pedidoDAO;

    public TiendaControlador() {
        this.clienteDAO = DAOFactory.getClienteDAO();
        this.articuloDAO = DAOFactory.getArticuloDAO();
        this.pedidoDAO = DAOFactory.getPedidoDAO();
    }

    public boolean insertarCliente(String email, String nombre, String domicilio, String nif, String tipoCliente) {
        if (email == null || email.isBlank() ||
                nombre == null || nombre.isBlank() ||
                domicilio == null || domicilio.isBlank() ||
                nif == null || nif.isBlank()) {
            return false;
        }

        if (clienteDAO.buscarPorEmail(email) != null) {
            return false;
        }

        Cliente cliente;

        if ("PREMIUM".equalsIgnoreCase(tipoCliente)) {
            cliente = new ClientePremium(0, email, nombre, domicilio, nif);
        } else {
            cliente = new ClienteEstandar(0, email, nombre, domicilio, nif);
        }

        clienteDAO.insertar(cliente);
        return true;
    }

    public boolean insertarArticulo(String codigo, String descripcion, double precioVenta, double gastosEnvio, int tiempoPreparacion) {
        if (codigo == null || codigo.isBlank() ||
                descripcion == null || descripcion.isBlank() ||
                precioVenta < 0 || gastosEnvio < 0 || tiempoPreparacion < 0) {
            return false;
        }

        if (articuloDAO.buscarPorCodigo(codigo) != null) {
            return false;
        }

        Articulo articulo = new Articulo(0, codigo, descripcion, precioVenta, gastosEnvio, tiempoPreparacion);
        articuloDAO.insertar(articulo);
        return true;
    }

    public boolean insertarPedido(int idCliente, int idArticulo, int cantidad) {
        if (cantidad <= 0) {
            return false;
        }

        Cliente cliente = obtenerClientes().stream()
                .filter(c -> c.getIdCliente() == idCliente)
                .findFirst()
                .orElse(null);

        Articulo articulo = obtenerArticulos().stream()
                .filter(a -> a.getIdArticulo() == idArticulo)
                .findFirst()
                .orElse(null);

        if (cliente == null || articulo == null) {
            return false;
        }

        Pedido pedido = new Pedido(0, cliente, articulo, cantidad, LocalDateTime.now());
        pedidoDAO.insertar(pedido);
        return true;
    }

    public boolean marcarPedidoEnviado(int idPedido) {
        Pedido pedido = pedidoDAO.buscarPorId(idPedido);

        if (pedido == null) {
            return false;
        }

        pedido.setEstado("ENVIADO");
        pedidoDAO.actualizar(pedido);
        return true;
    }

    public List<Cliente> obtenerClientes() {
        return clienteDAO.obtenerTodos();
    }

    public List<Articulo> obtenerArticulos() {
        return articuloDAO.obtenerTodos();
    }

    public List<Pedido> obtenerPedidos() {
        return pedidoDAO.obtenerTodos();
    }

    public List<Pedido> obtenerPedidosPendientes() {
        return pedidoDAO.obtenerPedidosPendientes();
    }

    public List<Pedido> obtenerPedidosEnviados() {
        return pedidoDAO.obtenerPedidosEnviados();
    }

    public List<Pedido> obtenerPedidosPendientesCliente(String email) {
        return pedidoDAO.obtenerPedidosPendientesCliente(email);
    }

    public List<Pedido> obtenerPedidosEnviadosCliente(String email) {
        return pedidoDAO.obtenerPedidosEnviadosCliente(email);
    }
}