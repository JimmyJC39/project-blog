package com.bisa.project_blog.datasources;

import com.bisa.project_blog.application.business.repository.IComentarioRepository;
import com.bisa.project_blog.datasources.crud.ComentarioCrudRepository;
import com.bisa.project_blog.datasources.entity.ComentarioEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class ComentarioRepository implements IComentarioRepository {

    @Autowired
    private ComentarioCrudRepository comentarioCrudRepository;

    @Override
    public ComentarioEntity save(ComentarioEntity comentario) {
        return this.comentarioCrudRepository.save(comentario);
    }
}
