package com.bisa.project_blog.datasources.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "comentario")
@Getter
@Setter
public class ComentarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreComentador;

    private String correoComentador;

    private String paisResidenciaComentador;

    private String contenido;

    private Integer puntuacion;

    private LocalDateTime fechaComentario;

    // Relación ManyToOne con BlogEntity
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "blog_id", nullable = false)
    @JsonBackReference
    private BlogEntity blog;

    // Validación simple para puntuación (entre 0 y 10)
    @PrePersist
    @PreUpdate
    private void validarPuntuacion() {
        if (puntuacion == null || puntuacion < 0 || puntuacion > 10) {
            throw new IllegalArgumentException("La puntuación debe estar entre 0 y 10");
        }
    }
}
