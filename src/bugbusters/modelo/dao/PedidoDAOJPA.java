package bugbusters.modelo.dao;

import bugbusters.modelo.Pedido;
import bugbusters.modelo.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;

import java.util.ArrayList;
import java.util.List;

public class PedidoDAOJPA implements PedidoDAO {

    @Override
    public void insertar(Pedido pedido) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(pedido);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al insertar pedido: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public Pedido buscarPorId(int idPedido) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT p FROM Pedido p " +
                                    "JOIN FETCH p.cliente " +
                                    "JOIN FETCH p.articulo " +
                                    "WHERE p.idPedido = :idPedido", Pedido.class)
                    .setParameter("idPedido", idPedido)
                    .getSingleResult();

        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            System.out.println("Error al buscar pedido: " + e.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Pedido> obtenerTodos() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT p FROM Pedido p " +
                                    "JOIN FETCH p.cliente " +
                                    "JOIN FETCH p.articulo " +
                                    "ORDER BY p.idPedido", Pedido.class)
                    .getResultList();

        } catch (Exception e) {
            System.out.println("Error al obtener pedidos: " + e.getMessage());
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Pedido> obtenerPedidosPendientes() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT p FROM Pedido p " +
                                    "JOIN FETCH p.cliente " +
                                    "JOIN FETCH p.articulo " +
                                    "WHERE UPPER(p.estado) = 'PENDIENTE' " +
                                    "ORDER BY p.idPedido", Pedido.class)
                    .getResultList();

        } catch (Exception e) {
            System.out.println("Error al obtener pedidos pendientes: " + e.getMessage());
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Pedido> obtenerPedidosEnviados() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT p FROM Pedido p " +
                                    "JOIN FETCH p.cliente " +
                                    "JOIN FETCH p.articulo " +
                                    "WHERE UPPER(p.estado) = 'ENVIADO' " +
                                    "ORDER BY p.idPedido", Pedido.class)
                    .getResultList();

        } catch (Exception e) {
            System.out.println("Error al obtener pedidos enviados: " + e.getMessage());
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Pedido> obtenerPedidosPendientesCliente(String email) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT p FROM Pedido p " +
                                    "JOIN FETCH p.cliente c " +
                                    "JOIN FETCH p.articulo " +
                                    "WHERE LOWER(c.email) = LOWER(:email) " +
                                    "AND UPPER(p.estado) = 'PENDIENTE' " +
                                    "ORDER BY p.idPedido", Pedido.class)
                    .setParameter("email", email)
                    .getResultList();

        } catch (Exception e) {
            System.out.println("Error al obtener pedidos pendientes del cliente: " + e.getMessage());
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Pedido> obtenerPedidosEnviadosCliente(String email) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT p FROM Pedido p " +
                                    "JOIN FETCH p.cliente c " +
                                    "JOIN FETCH p.articulo " +
                                    "WHERE LOWER(c.email) = LOWER(:email) " +
                                    "AND UPPER(p.estado) = 'ENVIADO' " +
                                    "ORDER BY p.idPedido", Pedido.class)
                    .setParameter("email", email)
                    .getResultList();

        } catch (Exception e) {
            System.out.println("Error al obtener pedidos enviados del cliente: " + e.getMessage());
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    @Override
    public void eliminar(int idPedido) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Pedido pedido = em.find(Pedido.class, idPedido);

            if (pedido == null) {
                System.out.println("No existe ningun pedido con ese id.");
                tx.rollback();
                return;
            }

            em.remove(pedido);
            tx.commit();

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al eliminar pedido: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public void actualizar(Pedido pedido) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Pedido pedidoBD = em.find(Pedido.class, pedido.getIdPedido());

            if (pedidoBD == null) {
                System.out.println("No existe ningun pedido con ese id.");
                tx.rollback();
                return;
            }

            pedidoBD.setEstado(pedido.getEstado());
            pedidoBD.setCantidad(pedido.getCantidad());
            pedidoBD.setFechaHora(pedido.getFechaHora());
            pedidoBD.setCliente(pedido.getCliente());
            pedidoBD.setArticulo(pedido.getArticulo());

            tx.commit();

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al actualizar pedido: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}