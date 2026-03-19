package bugbusters.modelo.dao;

import bugbusters.modelo.Cliente;

import java.util.List;

public interface ClienteDAO {

    void insertar(Cliente cliente);

    Cliente buscarPorEmail(String email);

    List<Cliente> obtenerTodos();

    void actualizar(Cliente cliente);

    void eliminar(String email);
}