package com.bisa.project_blog.datasources.crud;

import com.bisa.project_blog.datasources.entity.ComentarioEntity;
import org.springframework.data.repository.CrudRepository;

public interface ComentarioCrudRepository extends CrudRepository<ComentarioEntity, Long> {

}
