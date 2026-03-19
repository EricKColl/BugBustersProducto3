package bugbusters.modelo.factory;

import bugbusters.modelo.dao.ArticuloDAO;
import bugbusters.modelo.dao.ArticuloDAOMySQL;
import bugbusters.modelo.dao.ClienteDAO;
import bugbusters.modelo.dao.ClienteDAOMySQL;
import bugbusters.modelo.dao.PedidoDAO;
import bugbusters.modelo.dao.PedidoDAOMySQL;

public class DAOFactory {

    public static ClienteDAO getClienteDAO() {
        return new ClienteDAOMySQL();
    }

    public static ArticuloDAO getArticuloDAO() {
        return new ArticuloDAOMySQL();
    }

    public static PedidoDAO getPedidoDAO() {
        return new PedidoDAOMySQL();
    }
}