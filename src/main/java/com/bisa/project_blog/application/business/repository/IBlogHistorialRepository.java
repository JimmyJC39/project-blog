package com.bisa.project_blog.application.business.repository;

import com.bisa.project_blog.datasources.entity.BlogHistorialEntity;

import java.util.List;
import java.util.Optional;

public interface IBlogHistorialRepository {
    BlogHistorialEntity save(BlogHistorialEntity blogHistorial);

    Optional<List<BlogHistorialEntity>> findByBlogId(Long id);
}
