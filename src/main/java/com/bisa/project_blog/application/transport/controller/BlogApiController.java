package com.bisa.project_blog.application.transport.controller;

import ch.qos.logback.core.model.processor.ProcessorException;
import com.bisa.project_blog.api.transport.request.BlogRequest;
import com.bisa.project_blog.api.transport.response.BlogResponse;
import com.bisa.project_blog.datasources.entity.BlogEntity;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@OpenAPIDefinition(info = @Info(
        title = "Api de Blogs del Blog",
        description = "Esta API permite la gestion de blogs del Blog"
))
@RequestMapping("/blog")
public interface BlogApiController {
    @PostMapping(value = "/guardar", produces = {"application/json"})
    @Operation(
            tags = {"Creacion de blog"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Solicitud Procesada",
                            content = @Content(schema = @Schema(implementation = BlogEntity.class))),
                    @ApiResponse(responseCode = "400", description = "El cuerpo de la solicitud es invalido",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "422", description = "No se pudo procesar la solicitud",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "500", description = "Error interno en el servicio",
                            content = @Content(schema = @Schema(implementation = Error.class)))
            }
    )
    ResponseEntity<?> guardarBlog(@RequestBody BlogRequest blog) throws ProcessorException;

    @PatchMapping(value = "/actualizar", produces = {"application/json"})
    @Operation(
            tags = {"Actualizacion de blog"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Solicitud Procesada",
                            content = @Content(schema = @Schema(implementation = BlogEntity.class))),
                    @ApiResponse(responseCode = "400", description = "El cuerpo de la solicitud es invalido",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "422", description = "No se pudo procesar la solicitud",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "500", description = "Error interno en el servicio",
                            content = @Content(schema = @Schema(implementation = Error.class)))
            }
    )
    ResponseEntity<?> actualizarBlog(@RequestBody BlogRequest blog) throws ProcessorException;

    @GetMapping(value = "/listar", produces = {"application/json"})
    @Operation(
            tags = {"Listado de blogs"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Solicitud Procesada",
                            content = @Content(schema = @Schema(implementation = BlogEntity.class))),
                    @ApiResponse(responseCode = "400", description = "El cuerpo de la solicitud es invalido",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "422", description = "No se pudo procesar la solicitud",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "500", description = "Error interno en el servicio",
                            content = @Content(schema = @Schema(implementation = Error.class)))
            }
    )
    ResponseEntity<List<BlogResponse>> obtenerBlogs() throws ProcessorException;

    @GetMapping(value = "/{identificador}", produces = {"application/json"})
    @Operation(
            tags = {"Detalle de blog"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Solicitud Procesada",
                            content = @Content(schema = @Schema(implementation = BlogEntity.class))),
                    @ApiResponse(responseCode = "400", description = "El cuerpo de la solicitud es invalido",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "422", description = "No se pudo procesar la solicitud",
                            content = @Content(schema = @Schema(implementation = Error.class))),
                    @ApiResponse(responseCode = "500", description = "Error interno en el servicio",
                            content = @Content(schema = @Schema(implementation = Error.class)))
            }
    )
    ResponseEntity<BlogResponse> obtenerBlog(@PathVariable Long identificador) throws ProcessorException;
}

