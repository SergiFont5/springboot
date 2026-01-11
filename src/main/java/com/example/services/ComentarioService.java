package com.example.services;

import com.example.entities.Comentario;
import com.example.entities.Publicacion;
import com.example.repository.ComentarioRepository;
import com.example.repository.PublicacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComentarioService {

    @Autowired
    private ComentarioRepository comentarioRepository;

    @Autowired
    private PublicacionRepository publicacionRepository;

    public List<Comentario> getAllComentarios() {
        return comentarioRepository.findAll();
    }

    public Comentario getComentarioById(long id) {
        return comentarioRepository.findById(id);
    }

    public List<Comentario> getComentariosByPublicacionId(long publicacionId) {
        return comentarioRepository.findByPublicacionId(publicacionId);
    }

    public Comentario createComentario(String contenido, long publicacionId) {
        Publicacion publicacion = publicacionRepository.findById(publicacionId);
        if (publicacion == null) {
            throw new IllegalArgumentException("Publicacion no encontrada con id: " + publicacionId);
        }
        Comentario comentario = new Comentario(contenido, LocalDateTime.now(), publicacion);
        return comentarioRepository.save(comentario);
    }

    public Comentario updateComentario(long id, String contenido) {
        Comentario comentario = comentarioRepository.findById(id);
        if (comentario == null) {
            throw new IllegalArgumentException("Comentario no encontrado con id: " + id);
        }
        comentario.setContenido(contenido);
        return comentarioRepository.update(comentario);
    }

    public void deleteComentario(long id) {
        comentarioRepository.deleteById(id);
    }

}
