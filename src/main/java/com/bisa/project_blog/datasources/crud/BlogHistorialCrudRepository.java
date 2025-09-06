package com.bisa.project_blog.datasources.crud;

import com.bisa.project_blog.datasources.entity.BlogHistorialEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface BlogHistorialCrudRepository extends CrudRepository<BlogHistorialEntity, Long> {
    Optional<List<BlogHistorialEntity>> findByBlogId(Long id);
}
