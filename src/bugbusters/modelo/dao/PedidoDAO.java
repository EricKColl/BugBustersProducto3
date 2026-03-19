package bugbusters.modelo.dao;

import bugbusters.modelo.Pedido;
import java.util.List;

public interface PedidoDAO {

    void insertar(Pedido pedido);

    Pedido buscarPorId(int idPedido);

    List<Pedido> obtenerTodos();

    List<Pedido> obtenerPedidosPendientes();

    List<Pedido> obtenerPedidosEnviados();

    List<Pedido> obtenerPedidosPendientesCliente(String email);

    List<Pedido> obtenerPedidosEnviadosCliente(String email);

    void eliminar(int idPedido);

    void actualizar(Pedido pedido); // 🔥 NUEVO
}