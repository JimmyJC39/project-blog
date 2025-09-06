package com.bisa.project_blog.api.transport.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class ComentarioRequest {
    private String nombreComentador;
    private String correoComentador;
    private String paisResidenciaComentador;
    private String contenido;
    private Integer puntuacion;
    private Long blogId;
}
