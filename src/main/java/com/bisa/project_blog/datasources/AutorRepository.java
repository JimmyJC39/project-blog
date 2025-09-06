package com.bisa.project_blog.datasources;

import com.bisa.project_blog.application.business.repository.IAutorRepository;
import com.bisa.project_blog.datasources.crud.AutorCrudRepository;
import com.bisa.project_blog.datasources.entity.AutorEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class AutorRepository implements IAutorRepository {

    @Autowired
    private AutorCrudRepository autorCrudRepository;

    @Override
    public AutorEntity save(AutorEntity autor) {
        return this.autorCrudRepository.save(autor);
    }

    @Override
    public Optional<AutorEntity> findById(Long id) {
        return this.autorCrudRepository.findById(id);
    }
}
