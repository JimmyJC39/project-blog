package com.bisa.project_blog.application.business.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@ToString
@Getter
@Setter
@AllArgsConstructor
public class ErrorResponseException {
    private String estado;
    private List<String> errores;
}
