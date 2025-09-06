package com.bisa.project_blog.application.business.interactors;

import ch.qos.logback.core.model.processor.ProcessorException;
import com.bisa.project_blog.api.transport.request.ComentarioRequest;
import com.bisa.project_blog.application.business.exceptions.BusinessException;
import com.bisa.project_blog.datasources.BlogRepository;
import com.bisa.project_blog.datasources.ComentarioRepository;
import com.bisa.project_blog.datasources.entity.BlogEntity;
import com.bisa.project_blog.datasources.entity.ComentarioEntity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ComentarioInteractor {
    @Autowired
    private BlogRepository blogRepository;

    @Autowired
    private ComentarioRepository comentarioRepository;

    @Autowired
    private ModelMapper modelMapper;

    public ComentarioEntity guardarComentario(ComentarioRequest comentario) throws ProcessorException {
        // Buscar autor en la base de datos
        BlogEntity blog = blogRepository.findOne(comentario.getBlogId())
                .orElseThrow(() -> new BusinessException("Blog no encontrado"));

        if (Boolean.FALSE.equals(blog.getPermiteComentarios())) {
            throw new BusinessException("No se pueden registrar comentarios en este blog");
        }

        ComentarioEntity comentarioEntity = modelMapper.map(comentario, ComentarioEntity.class);
        comentarioEntity.setId(null);
        comentarioEntity.setBlog(blog);
        comentarioEntity.setFechaComentario(LocalDateTime.now());

        return this.comentarioRepository.save(comentarioEntity);
    }
}
