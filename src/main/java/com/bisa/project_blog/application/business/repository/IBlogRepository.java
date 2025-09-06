package com.bisa.project_blog.application.business.repository;

import com.bisa.project_blog.datasources.entity.BlogEntity;

import java.util.List;
import java.util.Optional;

public interface IBlogRepository {
    BlogEntity save(BlogEntity blog);

    List<BlogEntity> findAll();

    Optional<BlogEntity> findOne(Long id);
    boolean existsById(Long id);
}
