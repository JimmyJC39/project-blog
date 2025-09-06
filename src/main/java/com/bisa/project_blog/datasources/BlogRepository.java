package com.bisa.project_blog.datasources;

import com.bisa.project_blog.application.business.repository.IBlogRepository;
import com.bisa.project_blog.datasources.crud.BlogCrudRepository;
import com.bisa.project_blog.datasources.entity.BlogEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BlogRepository implements IBlogRepository {

    @Autowired
    private BlogCrudRepository blogCrudRepository;

    @Override
    public BlogEntity save(BlogEntity blog) {
        return this.blogCrudRepository.save(blog);
    }

    @Override
    public List<BlogEntity> findAll() {
        return (List<BlogEntity>) this.blogCrudRepository.findAll();
    }

    @Override
    public Optional<BlogEntity> findOne(Long id) {
        return this.blogCrudRepository.findById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return this.blogCrudRepository.existsById(id);
    }


}
