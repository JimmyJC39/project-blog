package com.bisa.project_blog.application.transport.controller;

import ch.qos.logback.core.model.processor.ProcessorException;
import com.bisa.project_blog.api.transport.request.ComentarioRequest;
import com.bisa.project_blog.application.business.exceptions.ErrorResponseException;
import com.bisa.project_blog.application.business.interactors.ComentarioInteractor;
import com.bisa.project_blog.application.business.validators.JsonSchemaValidator;
import com.networknt.schema.ValidationMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@Slf4j
public class ComentarioController implements ComentarioApiController{

    private final ComentarioInteractor comentarioService;

    public ComentarioController(ComentarioInteractor comentarioService) {
        this.comentarioService = comentarioService;
    }

    @Override
    public ResponseEntity<?> guardarComenatario(ComentarioRequest comentario) throws ProcessorException {
        log.info("Iniciando registro de Blog: {}", comentario.toString());

        //Validación JsonSchema
        Set<ValidationMessage> errors = JsonSchemaValidator.validar(comentario,"/schemas/json/guardar-comentario.json");

        if (!errors.isEmpty()) {
            List<String> errores = errors.stream()
                    .map(ValidationMessage::getMessage)
                    .collect(Collectors.toList());
            ErrorResponseException respuesta = new ErrorResponseException("error", errores);
            return ResponseEntity.badRequest().body(respuesta);
        }
        return ResponseEntity.ok(this.comentarioService.guardarComentario(comentario));
    }
}
