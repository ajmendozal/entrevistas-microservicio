package com.ejemplo.guia_microservicio.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
/**
 * Entidad de dominio que representa una compañia
 * En la arquitectura hexagonal, las entidiades de dominio contienen los datos y reglas
 * de negocio fundamentales
 */

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Company {
    private Long id;
    private String name;
}

