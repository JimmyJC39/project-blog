package com.bisa.project_blog.domain.converters;

import com.bisa.project_blog.domain.dto.ContenidoBlogDto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.List;

@Converter
public class ContenidoBlogConverter implements AttributeConverter<List<ContenidoBlogDto>, String> {
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(List<ContenidoBlogDto> attribute) {
        try {
            return mapper.writeValueAsString(attribute);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error al serializar contenidoRico", e);
        }
    }

    @Override
    public List<ContenidoBlogDto> convertToEntityAttribute(String dbData) {
        try {
            return mapper.readValue(dbData, new TypeReference<>() {});
        } catch (Exception e) {
            throw new IllegalArgumentException("Error al deserializar contenidoRico", e);
        }
    }
}
