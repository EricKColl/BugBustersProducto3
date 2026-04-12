package bugbusters.modelo.factory;

import bugbusters.modelo.dao.ArticuloDAO;
import bugbusters.modelo.dao.ArticuloDAOJPA;
import bugbusters.modelo.dao.ClienteDAO;
import bugbusters.modelo.dao.ClienteDAOJPA;
import bugbusters.modelo.dao.PedidoDAO;
import bugbusters.modelo.dao.PedidoDAOJPA;

public class DAOFactory {

    public static ClienteDAO getClienteDAO() {
        return new ClienteDAOJPA();
    }

    public static ArticuloDAO getArticuloDAO() {
        return new ArticuloDAOJPA();
    }

    public static PedidoDAO getPedidoDAO() {
        return new PedidoDAOJPA();
    }
}