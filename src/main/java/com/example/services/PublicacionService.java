package com.example.services;

import com.example.entities.Publicacion;
import com.example.repository.PublicacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PublicacionService {

    @Autowired
    private PublicacionRepository publicacionRepository;

    public List<Publicacion> getAllPublicaciones() {
        return publicacionRepository.findAll();
    }

    public Publicacion getPublicacionById(long id) {
        return publicacionRepository.findById(id);
    }

    public Publicacion createPublicacion(String titulo, String contenido) {
        Publicacion publicacion = new Publicacion(titulo, contenido, LocalDateTime.now());
        return publicacionRepository.save(publicacion);
    }

    public Publicacion updatePublicacion(long id, String titulo, String contenido) {
        Publicacion publicacion = publicacionRepository.findById(id);
        if (publicacion == null) {
            throw new IllegalArgumentException("Publicacion no encontrada con id: " + id);
        }
        publicacion.setTitulo(titulo);
        publicacion.setContenido(contenido);
        return publicacionRepository.update(publicacion);
    }

    public void deletePublicacion(long id) {
        publicacionRepository.deleteById(id);
    }

}
