package com.example.repository;

import com.example.entities.Comentario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ComentarioRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public Comentario save(Comentario comentario) {
        entityManager.persist(comentario);
        return comentario;
    }

    public Comentario findById(long id) {
        return entityManager.find(Comentario.class, id);
    }

    public List<Comentario> findAll() {
        return entityManager.createQuery("FROM Comentario c", Comentario.class).getResultList();
    }

    public List<Comentario> findByPublicacionId(long publicacionId) {
        return entityManager.createQuery("FROM Comentario c WHERE c.publicacion.id = :publicacionId", Comentario.class)
                .setParameter("publicacionId", publicacionId)
                .getResultList();
    }

    @Transactional
    public Comentario update(Comentario comentario) {
        return entityManager.merge(comentario);
    }

    @Transactional
    public void deleteById(long id) {
        Comentario comentario = findById(id);
        if (comentario != null) {
            entityManager.remove(comentario);
        }
    }

}
