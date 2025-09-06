package com.bisa.project_blog.application.transport.controller;

import ch.qos.logback.core.model.processor.ProcessorException;
import com.bisa.project_blog.api.transport.request.BlogRequest;
import com.bisa.project_blog.api.transport.response.BlogResponse;
import com.bisa.project_blog.application.business.exceptions.ErrorResponseException;
import com.bisa.project_blog.application.business.interactors.BlogInteractor;
import com.bisa.project_blog.application.business.validators.JsonSchemaValidator;
import com.networknt.schema.ValidationMessage;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
@Log4j2
public class BlogController implements BlogApiController{

    private final BlogInteractor blogService;

    @Override
    public ResponseEntity<?> guardarBlog(BlogRequest blog) throws ProcessorException {
        log.info("Iniciando registro de Blog: {}", blog.toString());

        //Validación JsonSchema
        Set<ValidationMessage> errors = JsonSchemaValidator.validar(blog,"/schemas/json/guardar-blog.json");

        if (!errors.isEmpty()) {
            List<String> errores = errors.stream()
                    .map(ValidationMessage::getMessage)
                    .collect(Collectors.toList());
            ErrorResponseException respuesta = new ErrorResponseException("error", errores);
            return ResponseEntity.badRequest().body(respuesta);
        }

        return ResponseEntity.ok(this.blogService.guardarBlog(blog));

    }

    @Override
    public ResponseEntity<?> actualizarBlog(BlogRequest blog) throws ProcessorException {
        log.info("Iniciando actualizacion de Blog: {}", blog.toString());

        //Validación JsonSchema
        Set<ValidationMessage> errors = JsonSchemaValidator.validar(blog,"/schemas/json/actualizar-blog.json");

        if (!errors.isEmpty()) {
            List<String> errores = errors.stream()
                    .map(ValidationMessage::getMessage)
                    .collect(Collectors.toList());
            ErrorResponseException respuesta = new ErrorResponseException("error", errores);
            return ResponseEntity.badRequest().body(respuesta);
        }

        return ResponseEntity.ok(this.blogService.actualizarBlog(blog));
    }

    @Override
    public ResponseEntity<List<BlogResponse>> obtenerBlogs() throws ProcessorException {
        return ResponseEntity.ok(this.blogService.listarBlogs());
    }

    @Override
    public ResponseEntity<BlogResponse> obtenerBlog(Long identificador) throws ProcessorException {
        return ResponseEntity.ok(this.blogService.obtenerBlog(identificador));
    }
}
