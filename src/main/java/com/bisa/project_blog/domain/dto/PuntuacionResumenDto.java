package com.bisa.project_blog.domain.dto;

import lombok.*;

@ToString
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PuntuacionResumenDto {
    private Integer min;
    private Integer max;
    private Double promedio;
}
