package com.bisa.project_blog.application.business.interactors;

import com.bisa.project_blog.api.transport.request.AutorRequest;
import com.bisa.project_blog.datasources.AutorRepository;
import com.bisa.project_blog.datasources.entity.AutorEntity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AutorInteractor {

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private ModelMapper modelMapper;

    public AutorEntity guardarAutor(AutorRequest autor) {
        AutorEntity autorEntity = modelMapper.map(autor, AutorEntity.class);
        return this.autorRepository.save(autorEntity);
    }

}
