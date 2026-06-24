package org.example.repository;

import jakarta.persistence.EntityManager;
import org.example.JpaUtil;

import java.util.List;

public abstract class JpaRepository<T, ID> {

    private final Class<T> entityClass;

    protected JpaRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public void save(T entity) {
        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(entity);

            em.getTransaction().commit();

        } catch (Exception exception) {
            em.getTransaction().rollback();
            throw exception;
        } finally {
            em.close();
        }
    }

    public T findById(ID id) {

        try (EntityManager em = JpaUtil.getEntityManager()) {
            return em.find(entityClass, id);
        }
    }

    public List<T> findAll() {

        try (EntityManager em = JpaUtil.getEntityManager()) {
            return em.createQuery(
                    "FROM " + entityClass.getSimpleName(),
                    entityClass
            ).getResultList();
        }
    }

    public void delete(ID id) {
        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            T entity = em.find(entityClass, id);

            if (entity != null) {
                em.remove(entity);
            }

            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}