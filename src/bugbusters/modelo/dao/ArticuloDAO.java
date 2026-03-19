package bugbusters.modelo.dao;

import bugbusters.modelo.Articulo;

import java.util.List;

public interface ArticuloDAO {

    void insertar(Articulo articulo);

    Articulo buscarPorCodigo(String codigo);

    List<Articulo> obtenerTodos();

    void actualizar(Articulo articulo);

    void eliminar(String codigo);
}