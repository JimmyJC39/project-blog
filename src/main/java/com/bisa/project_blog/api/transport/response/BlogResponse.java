package com.bisa.project_blog.api.transport.response;

import com.bisa.project_blog.domain.dto.ContenidoBlogDto;
import com.bisa.project_blog.domain.dto.PuntuacionResumenDto;
import com.bisa.project_blog.datasources.entity.AutorEntity;
import com.bisa.project_blog.datasources.entity.ComentarioEntity;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BlogResponse {
    private Long id;
    private String titulo;
    private String tema;
    private List<ContenidoBlogDto> contenido;
    private String periodicidad;
    private Boolean permiteComentarios;
    private LocalDateTime fechaCreacion;
    private AutorEntity autor;
    private List<ComentarioEntity> comentarios;
    private PuntuacionResumenDto resumenPuntuaciones;
}
