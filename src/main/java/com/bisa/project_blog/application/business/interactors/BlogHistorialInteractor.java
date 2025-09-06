package com.bisa.project_blog.application.business.interactors;

import com.bisa.project_blog.datasources.BlogHistorialRepository;
import com.bisa.project_blog.datasources.entity.BlogHistorialEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogHistorialInteractor {

    @Autowired
    BlogHistorialRepository blogHistorialRepository;

    public List<BlogHistorialEntity> obtenerHistorialBlog(Long id) {
        List<BlogHistorialEntity> blogHistorial = blogHistorialRepository.findByBlogId(id)
                .orElseThrow(() -> new RuntimeException("Sin hisotrial de Blog"));

        return blogHistorial;
    }
}
