package bugbusters.modelo.dao;

import bugbusters.modelo.Articulo;
import bugbusters.modelo.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;

import java.util.ArrayList;
import java.util.List;

public class ArticuloDAOJPA implements ArticuloDAO {

    @Override
    public void insertar(Articulo articulo) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(articulo);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al insertar articulo: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public Articulo buscarPorCodigo(String codigo) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT a FROM Articulo a WHERE a.codigo = :codigo", Articulo.class)
                    .setParameter("codigo", codigo)
                    .getSingleResult();

        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            System.out.println("Error al buscar articulo por codigo: " + e.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Articulo> obtenerTodos() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT a FROM Articulo a", Articulo.class)
                    .getResultList();

        } catch (Exception e) {
            System.out.println("Error al obtener todos los articulos: " + e.getMessage());
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    @Override
    public void actualizar(Articulo articulo) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Articulo articuloBD = em.createQuery(
                            "SELECT a FROM Articulo a WHERE a.codigo = :codigo", Articulo.class)
                    .setParameter("codigo", articulo.getCodigo())
                    .getSingleResult();

            articuloBD.setDescripcion(articulo.getDescripcion());
            articuloBD.setPrecioVenta(articulo.getPrecioVenta());
            articuloBD.setGastosEnvio(articulo.getGastosEnvio());
            articuloBD.setTiempoPreparacion(articulo.getTiempoPreparacion());

            tx.commit();

        } catch (NoResultException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("No existe ningun articulo con ese codigo.");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al actualizar articulo: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public void eliminar(String codigo) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Articulo articulo = em.createQuery(
                            "SELECT a FROM Articulo a WHERE a.codigo = :codigo", Articulo.class)
                    .setParameter("codigo", codigo)
                    .getSingleResult();

            em.remove(articulo);

            tx.commit();

        } catch (NoResultException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("No existe ningun articulo con ese codigo.");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al eliminar articulo: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}