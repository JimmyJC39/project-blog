package com.bisa.project_blog.datasources.entity;

import com.bisa.project_blog.domain.converters.ContenidoBlogConverter;
import com.bisa.project_blog.domain.dto.ContenidoBlogDto;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "blog_historial")
@Getter
@Setter
@NoArgsConstructor
public class BlogHistorialEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String tema;
    private String descripcionCambio;

    @Convert(converter = ContenidoBlogConverter.class)
    private List<ContenidoBlogDto> contenido;

    @Enumerated(EnumType.STRING)
    private BlogEntity.Periodicidad periodicidad;

    private Boolean permiteComentarios;

    private LocalDateTime fechaActualizacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "blog_id")
    @JsonBackReference
    private BlogEntity blog;
}
