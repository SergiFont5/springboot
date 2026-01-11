package com.example.controllers;

import com.example.entities.Publicacion;
import com.example.services.PublicacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/publicaciones")
public class PublicacionController {

    @Autowired
    private PublicacionService publicacionService;

    @GetMapping
    public ResponseEntity<List<Publicacion>> getAllPublicaciones() {
        List<Publicacion> publicaciones = publicacionService.getAllPublicaciones();
        return ResponseEntity.ok(publicaciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Publicacion> getPublicacionById(@PathVariable long id) {
        Publicacion publicacion = publicacionService.getPublicacionById(id);
        if (publicacion == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(publicacion);
    }

    @PostMapping
    public ResponseEntity<Publicacion> createPublicacion(@RequestBody Map<String, String> payload) {
        String titulo = payload.get("titulo");
        String contenido = payload.get("contenido");
        Publicacion publicacion = publicacionService.createPublicacion(titulo, contenido);
        return ResponseEntity.status(HttpStatus.CREATED).body(publicacion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Publicacion> updatePublicacion(@PathVariable long id, @RequestBody Map<String, String> payload) {
        try {
            String titulo = payload.get("titulo");
            String contenido = payload.get("contenido");
            Publicacion publicacion = publicacionService.updatePublicacion(id, titulo, contenido);
            return ResponseEntity.ok(publicacion);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublicacion(@PathVariable long id) {
        publicacionService.deletePublicacion(id);
        return ResponseEntity.noContent().build();
    }

}
