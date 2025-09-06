package com.bisa.project_blog.application.business.repository;

import com.bisa.project_blog.datasources.entity.ComentarioEntity;

public interface IComentarioRepository {
    ComentarioEntity save(ComentarioEntity comentario);
}
