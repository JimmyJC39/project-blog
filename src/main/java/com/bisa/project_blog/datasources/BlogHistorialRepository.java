package com.bisa.project_blog.datasources;

import com.bisa.project_blog.application.business.repository.IBlogHistorialRepository;
import com.bisa.project_blog.datasources.crud.BlogHistorialCrudRepository;
import com.bisa.project_blog.datasources.entity.BlogHistorialEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BlogHistorialRepository implements IBlogHistorialRepository {
    @Autowired
    private BlogHistorialCrudRepository blogHistorialCrudRepository;


    @Override
    public BlogHistorialEntity save(BlogHistorialEntity blogHistorial) {
        return this.blogHistorialCrudRepository.save(blogHistorial);
    }

    @Override
    public Optional<List<BlogHistorialEntity>> findByBlogId(Long id) {
        return this.blogHistorialCrudRepository.findByBlogId(id);
    }

}
