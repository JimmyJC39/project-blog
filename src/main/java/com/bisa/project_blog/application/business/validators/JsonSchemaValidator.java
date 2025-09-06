package com.bisa.project_blog.application.business.validators;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;

import java.io.InputStream;
import java.util.Set;

public class JsonSchemaValidator {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static Set<ValidationMessage> validar(Object objeto, String schemaPath) {
        try {
            InputStream schemaStream = JsonSchemaValidator.class.getResourceAsStream(schemaPath);
            JsonSchema schema = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7).getSchema(schemaStream);
            JsonNode node = mapper.valueToTree(objeto);
            return schema.validate(node);
        } catch (Exception e) {
            throw new RuntimeException("Error validando JSON Schema: " + e.getMessage(), e);
        }
    }
}
