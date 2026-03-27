package com.ebac.modulo59.model;

import com.ebac.modulo59.dto.Direccion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.List;

public class DireccionModel {

    private final EntityManager entityManager;

    public DireccionModel(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Direccion direccion) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.persist(direccion);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }

    public void update(Direccion direccion)  {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.merge(direccion);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }

    public Direccion getById(int id) {
        return entityManager.find(Direccion.class, id);
    }

    public void delete(Direccion direccion) {
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.remove(direccion);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }

    public List<Direccion> getDirecciones() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Direccion> cq = cb.createQuery(Direccion.class);

        Root<Direccion> rootEntry = cq.from(Direccion.class);
        CriteriaQuery<Direccion> select = cq.select(rootEntry);

        TypedQuery<Direccion> query = entityManager.createQuery(select);
        return query.getResultList();
    }

    /*public List<Direccion> getDirecciones() {
        String sqlQuery = "SELECT * FROM usuarios";

        return entityManager.createNativeQuery(sqlQuery, Direccion.class)
                .getResultList();
    }*/

}
