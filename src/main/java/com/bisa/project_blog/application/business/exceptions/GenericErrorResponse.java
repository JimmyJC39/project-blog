package com.bisa.project_blog.application.business.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
@AllArgsConstructor
public class GenericErrorResponse {
    private String estado;
    private String mensaje;
    private int codigo;
    private ZonedDateTime fecha;
    private String ruta;
    private String metodo;
}
