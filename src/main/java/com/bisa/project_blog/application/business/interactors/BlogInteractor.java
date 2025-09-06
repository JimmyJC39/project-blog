package com.bisa.project_blog.application.business.interactors;

import ch.qos.logback.core.model.processor.ProcessorException;
import com.bisa.project_blog.api.transport.request.BlogRequest;
import com.bisa.project_blog.api.transport.response.BlogResponse;
import com.bisa.project_blog.application.business.exceptions.BusinessException;
import com.bisa.project_blog.domain.dto.ContenidoBlogDto;
import com.bisa.project_blog.domain.dto.PuntuacionResumenDto;
import com.bisa.project_blog.datasources.AutorRepository;
import com.bisa.project_blog.datasources.BlogHistorialRepository;
import com.bisa.project_blog.datasources.BlogRepository;
import com.bisa.project_blog.datasources.entity.AutorEntity;
import com.bisa.project_blog.datasources.entity.BlogEntity;
import com.bisa.project_blog.datasources.entity.BlogHistorialEntity;
import com.bisa.project_blog.datasources.entity.ComentarioEntity;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.IntSummaryStatistics;
import java.util.List;

@Service
@Slf4j
public class BlogInteractor {
    @Autowired
    private BlogRepository blogRepository;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private BlogHistorialRepository blogHistorialRepository;

    @Autowired
    private ModelMapper modelMapper;


    public BlogEntity guardarBlog(BlogRequest blog) throws ProcessorException {
        // Buscar autor en la base de datos
        AutorEntity autor = autorRepository.findById(blog.getAutorId())
                .orElseThrow(() -> new BusinessException("Autor no encontrado"));

        log.info("Autor del Blog: {}", autor.toString());

        //Guardar Blog
        BlogEntity blogEntity = modelMapper.map(blog, BlogEntity.class);
        try {
            blogEntity.setPeriodicidad(BlogEntity.Periodicidad.valueOf(blog.getPeriodicidad().toUpperCase()));
        } catch (IllegalArgumentException ex) {
            throw new ProcessorException();
        }
        blogEntity.setId(null);
        blogEntity.setAutor(autor);
        blogEntity.setFechaCreacion(LocalDateTime.now());

        BlogEntity blogEntitySave = this.blogRepository.save(blogEntity);

        //Guarda Historico
        BlogHistorialEntity historial = modelMapper.map(blog, BlogHistorialEntity.class);
        historial.setId(null);
        historial.setBlog(blogEntitySave);
        historial.setFechaActualizacion(LocalDateTime.now());
        historial.setDescripcionCambio("Publicacion inicial");

        this.blogHistorialRepository.save(historial);

        return blogEntitySave;
    }

    public BlogEntity actualizarBlog(BlogRequest blog){

        BlogEntity blogEntity = blogRepository.findOne(blog.getId())
                .orElseThrow(() -> new BusinessException("Blog no encontrado para actualizar"));

        // Guardando historico blog
        BlogHistorialEntity historial = modelMapper.map(blogEntity, BlogHistorialEntity.class);
        historial.setId(null);
        historial.setBlog(blogEntity);
        historial.setFechaActualizacion(LocalDateTime.now());
        historial.setDescripcionCambio(blog.getDescripcionCambio());

        this.blogHistorialRepository.save(historial);

        // Actualizando blog
        blogEntity.setTitulo(blog.getTitulo());
        blogEntity.setTema(blog.getTema());
        blogEntity.setContenido(convertirContenido(blog.getContenido()));
        blogEntity.setPeriodicidad(BlogEntity.Periodicidad.valueOf(blog.getPeriodicidad()));
        blogEntity.setPermiteComentarios(blog.getPermiteComentarios());

        return this.blogRepository.save(blogEntity);

    }

    public List<BlogResponse> listarBlogs() {
        return blogRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public BlogResponse obtenerBlog(Long id) {
        BlogEntity blog = blogRepository.findOne(id)
                .orElseThrow(() -> new RuntimeException("Blog no encontrado"));
        return mapToResponse(blog);
    }

    public boolean exists(Long idProveedor){
        return this.blogRepository.existsById(idProveedor);
    }

    private BlogResponse mapToResponse(BlogEntity blog) {
        BlogResponse response = new BlogResponse();
        response.setId(blog.getId());
        response.setTitulo(blog.getTitulo());
        response.setTema(blog.getTema());
        response.setContenido(convertirContenido(blog.getContenido())); // si necesitas convertir contenido
        response.setPeriodicidad(blog.getPeriodicidad() != null ? blog.getPeriodicidad().name() : null);
        response.setPermiteComentarios(blog.getPermiteComentarios());
        response.setFechaCreacion(blog.getFechaCreacion());
        response.setAutor(blog.getAutor());
        response.setComentarios(blog.getComentarios());

        response.setResumenPuntuaciones(calcularResumenPuntuaciones(blog.getComentarios()));

        return response;
    }

    private PuntuacionResumenDto calcularResumenPuntuaciones(List<ComentarioEntity> comentarios) {
        if (comentarios == null || comentarios.isEmpty()) {
            return new PuntuacionResumenDto(0, 0, 0.0);
        }

        IntSummaryStatistics stats = comentarios.stream()
                .mapToInt(ComentarioEntity::getPuntuacion)
                .summaryStatistics();

        return new PuntuacionResumenDto(
                stats.getMin(),
                stats.getMax(),
                stats.getAverage()
        );
    }

    private List<ContenidoBlogDto> convertirContenido(List<ContenidoBlogDto> contenido) {
        if(contenido == null) return Collections.emptyList();
        return contenido.stream()
                .map(c -> new ContenidoBlogDto(c.getTipo(), c.getValor()))
                .toList();
    }

}
