package com.bisa.project_blog.application.transport.controller;

import ch.qos.logback.core.model.processor.ProcessorException;
import com.bisa.project_blog.application.business.interactors.BlogHistorialInteractor;
import com.bisa.project_blog.datasources.entity.BlogHistorialEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HistorialBlogController implements HistorialBlogApiController{

    @Autowired
    BlogHistorialInteractor blogHistorialService;

    @Override
    public ResponseEntity<List<BlogHistorialEntity>> obtenerHistorialBlog(Long identificadorBlog) throws ProcessorException {
        return ResponseEntity.ok(this.blogHistorialService.obtenerHistorialBlog(identificadorBlog));
    }

}
