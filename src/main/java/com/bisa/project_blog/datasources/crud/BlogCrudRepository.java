package com.bisa.project_blog.datasources.crud;

import com.bisa.project_blog.datasources.entity.BlogEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface BlogCrudRepository extends CrudRepository<BlogEntity, Long> {
    @EntityGraph(attributePaths = "comentarios")
    List<BlogEntity> findAll();
}
