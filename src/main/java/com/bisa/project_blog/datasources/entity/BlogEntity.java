package com.bisa.project_blog.datasources.entity;

import com.bisa.project_blog.domain.converters.ContenidoBlogConverter;
import com.bisa.project_blog.domain.dto.ContenidoBlogDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "blog")
@Getter
@Setter
@NoArgsConstructor
public class BlogEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String tema;

    @Convert(converter = ContenidoBlogConverter.class)
    private List<ContenidoBlogDto> contenido;
    private Periodicidad periodicidad;
    private Boolean permiteComentarios;
    private LocalDateTime fechaCreacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private AutorEntity autor;

    @OneToMany(mappedBy = "blog", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<ComentarioEntity> comentarios;

    @OneToMany(mappedBy = "blog", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<BlogHistorialEntity> historial;

    public enum Periodicidad{
        DIARIA, SEMANAL, MENSUAL
    }

}
