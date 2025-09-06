package com.bisa.project_blog.application.transport.controller;

import ch.qos.logback.core.model.processor.ProcessorException;
import com.bisa.project_blog.datasources.entity.BlogHistorialEntity;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@OpenAPIDefinition(info = @Info(
        title = "Api de Historial de Blogs",
        description = "Esta API permite gestionar el historial de blogs"
))
@RequestMapping("/historial-blog")
public interface HistorialBlogApiController {
    @GetMapping(value = "/{identificadorBlog}", produces = {"application/json"})
    @Operation(
            tags = {"Historial de Blog"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Solicitud Procesada",
                            content = @Content(schema = @Schema(implementation = BlogHistorialEntity.class))),
                    @ApiResponse(responseCode = "400", description = "El cuerpo de la solicitud es invalido",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "422", description = "No se pudo procesar la solicitud",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "500", description = "Error interno en el servicio",
                            content = @Content(schema = @Schema(implementation = Error.class)))
            }
    )
    ResponseEntity<List<BlogHistorialEntity>> obtenerHistorialBlog(@PathVariable Long identificadorBlog) throws ProcessorException;
}
