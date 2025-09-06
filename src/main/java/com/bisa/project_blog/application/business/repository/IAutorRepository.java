package com.bisa.project_blog.application.business.repository;

import com.bisa.project_blog.datasources.entity.AutorEntity;

import java.util.Optional;

public interface IAutorRepository {
    AutorEntity save(AutorEntity autor);
    Optional<AutorEntity> findById(Long id);
}
