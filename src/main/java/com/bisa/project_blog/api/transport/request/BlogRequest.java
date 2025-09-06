package com.bisa.project_blog.api.transport.request;

import com.bisa.project_blog.domain.dto.ContenidoBlogDto;
import lombok.*;

import java.util.List;

@ToString
@Getter
@Setter
public class BlogRequest {
    private Long id;
    private String titulo;
    private String tema;
    private String descripcionCambio;
    private List<ContenidoBlogDto> contenido;
    private String periodicidad;
    private Long autorId;
    private Boolean permiteComentarios;
    private String fechaCreacion;
}
