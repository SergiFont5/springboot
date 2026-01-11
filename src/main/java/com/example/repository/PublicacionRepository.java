package com.example.repository;

import com.example.entities.Publicacion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PublicacionRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public Publicacion save(Publicacion publicacion) {
        entityManager.persist(publicacion);
        return publicacion;
    }

    public Publicacion findById(long id) {
        return entityManager.find(Publicacion.class, id);
    }

    public List<Publicacion> findAll() {
        return entityManager.createQuery("FROM Publicacion p", Publicacion.class).getResultList();
    }

    @Transactional
    public Publicacion update(Publicacion publicacion) {
        return entityManager.merge(publicacion);
    }

    @Transactional
    public void deleteById(long id) {
        Publicacion publicacion = findById(id);
        if (publicacion != null) {
            entityManager.remove(publicacion);
        }
    }

}
