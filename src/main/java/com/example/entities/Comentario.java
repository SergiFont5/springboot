package com.example.entities;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "comentario")
public class Comentario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String contenido;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @ManyToOne
    @JoinColumn(name = "id_publicacion", nullable = false)
    @JsonBackReference
    private Publicacion publicacion;

    public Comentario() {
    }

    public Comentario(String contenido, LocalDateTime fechaCreacion, Publicacion publicacion) {
        this.contenido = contenido;
        this.fechaCreacion = fechaCreacion;
        this.publicacion = publicacion;
    }

    public String getContenido() {
        return contenido;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public Publicacion getPublicacion() {
        return publicacion;
    }

    public long getId() {
        return id;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    @Override
    public String toString() {
        return "Comentario{" + "id=" + id + ", contenido=" + contenido + ", fechaCreacion=" + fechaCreacion
                + ", publicacionId=" + (publicacion != null ? publicacion.getId() : null) + '}';
    }

}
