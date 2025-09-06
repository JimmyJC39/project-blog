package com.bisa.project_blog.application.transport.controller;

import ch.qos.logback.core.model.processor.ProcessorException;
import com.bisa.project_blog.api.transport.request.ComentarioRequest;
import com.bisa.project_blog.datasources.entity.ComentarioEntity;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@OpenAPIDefinition(info = @Info(
        title = "Api de Comentarios del Blog",
        description = "Esta API permite la gestion de comentarios del Blog"
))
@RequestMapping("/comentario")
public interface ComentarioApiController {
    @PostMapping(value = "/guardar", produces = {"application/json"})
    @Operation(
            tags = {"Gaurda comentario del blog"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Solicitud Procesada",
                            content = @Content(schema = @Schema(implementation = ComentarioEntity.class))),
                    @ApiResponse(responseCode = "400", description = "El cuerpo de la solicitud es invalido",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "422", description = "No se pudo procesar la solicitud",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "500", description = "Error interno en el servicio",
                            content = @Content(schema = @Schema(implementation = Error.class)))
            }
    )
    ResponseEntity<?> guardarComenatario(@RequestBody ComentarioRequest blog) throws ProcessorException;
}
