package com.bisa.project_blog.application.transport.controller;

import com.bisa.project_blog.api.transport.request.AutorRequest;
import com.bisa.project_blog.application.business.exceptions.ErrorResponseException;
import com.bisa.project_blog.application.business.interactors.AutorInteractor;
import com.bisa.project_blog.application.business.validators.JsonSchemaValidator;
import com.networknt.schema.ValidationMessage;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@Log4j2
public class AutorController implements AutorApiController{

    private final AutorInteractor autorService;

    public AutorController(AutorInteractor autorService) {
        this.autorService = autorService;
    }

    @Override
    public ResponseEntity<?> guardarAutor(AutorRequest autor) {

        log.info("Iniciando registro de Autor: {}", autor.toString());

        //Validación JsonSchema
        Set<ValidationMessage> errors = JsonSchemaValidator.validar(autor,"/schemas/json/guardar-autor.json");

        if (!errors.isEmpty()) {
            List<String> errores = errors.stream()
                    .map(ValidationMessage::getMessage)
                    .collect(Collectors.toList());
            ErrorResponseException respuesta = new ErrorResponseException("error", errores);
            return ResponseEntity.badRequest().body(respuesta);
        }

        return ResponseEntity.ok(this.autorService.guardarAutor(autor));
    }
}
