package bugbusters.modelo.dao;

import bugbusters.modelo.Cliente;
import bugbusters.modelo.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;

import java.util.ArrayList;
import java.util.List;

public class ClienteDAOJPA implements ClienteDAO {

    @Override
    public void insertar(Cliente cliente) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(cliente);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al insertar cliente: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public Cliente buscarPorEmail(String email) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT c FROM Cliente c WHERE c.email = :email", Cliente.class)
                    .setParameter("email", email)
                    .getSingleResult();

        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            System.out.println("Error al buscar cliente por email: " + e.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Cliente> obtenerTodos() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT c FROM Cliente c ORDER BY c.idCliente", Cliente.class)
                    .getResultList();

        } catch (Exception e) {
            System.out.println("Error al obtener todos los clientes: " + e.getMessage());
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    @Override
    public void actualizar(Cliente cliente) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            int filasActualizadas = em.createNativeQuery(
                            "UPDATE clientes SET nombre = ?, domicilio = ?, nif = ?, tipo_cliente = ? WHERE email = ?")
                    .setParameter(1, cliente.getNombre())
                    .setParameter(2, cliente.getDomicilio())
                    .setParameter(3, cliente.getNif())
                    .setParameter(4, cliente.getTipoCliente())
                    .setParameter(5, cliente.getEmail())
                    .executeUpdate();

            if (filasActualizadas == 0) {
                System.out.println("No existe ningun cliente con ese email.");
                tx.rollback();
                return;
            }

            tx.commit();

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al actualizar cliente: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public void eliminar(String email) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Cliente cliente = em.createQuery(
                            "SELECT c FROM Cliente c WHERE c.email = :email", Cliente.class)
                    .setParameter("email", email)
                    .getSingleResult();

            em.remove(cliente);

            tx.commit();

        } catch (NoResultException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("No existe ningun cliente con ese email.");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error al eliminar cliente: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}