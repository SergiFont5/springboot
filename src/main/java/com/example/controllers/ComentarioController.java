package com.example.controllers;

import com.example.entities.Comentario;
import com.example.services.ComentarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {

    @Autowired
    private ComentarioService comentarioService;

    @GetMapping
    public ResponseEntity<List<Comentario>> getAllComentarios() {
        List<Comentario> comentarios = comentarioService.getAllComentarios();
        return ResponseEntity.ok(comentarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comentario> getComentarioById(@PathVariable long id) {
        Comentario comentario = comentarioService.getComentarioById(id);
        if (comentario == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(comentario);
    }

    @GetMapping("/publicacion/{publicacionId}")
    public ResponseEntity<List<Comentario>> getComentariosByPublicacionId(@PathVariable long publicacionId) {
        List<Comentario> comentarios = comentarioService.getComentariosByPublicacionId(publicacionId);
        return ResponseEntity.ok(comentarios);
    }

    @PostMapping
    public ResponseEntity<Comentario> createComentario(@RequestBody Map<String, Object> payload) {
        try {
            String contenido = (String) payload.get("contenido");
            long publicacionId = ((Number) payload.get("publicacionId")).longValue();
            Comentario comentario = comentarioService.createComentario(contenido, publicacionId);
            return ResponseEntity.status(HttpStatus.CREATED).body(comentario);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comentario> updateComentario(@PathVariable long id, @RequestBody Map<String, String> payload) {
        try {
            String contenido = payload.get("contenido");
            Comentario comentario = comentarioService.updateComentario(id, contenido);
            return ResponseEntity.ok(comentario);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComentario(@PathVariable long id) {
        comentarioService.deleteComentario(id);
        return ResponseEntity.noContent().build();
    }

}
