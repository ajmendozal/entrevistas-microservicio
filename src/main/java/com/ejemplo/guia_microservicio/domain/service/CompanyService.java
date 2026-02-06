package com.ejemplo.guia_microservicio.domain.service;

import java.util.List;

import com.ejemplo.guia_microservicio.domain.model.Company;

/**
 * Servicio de dominio para la entidad Company
 * Defina la lógica de negocio central y las operacione que pueden realizarse sobre la entidad.
 * En la arquitectura hexagonal, los servicios de dominio encapsulan reglas y procesos propios del negocio
 */
public interface CompanyService {

    Company crear(Company company);
    Company llamarPorId(Long id);
    List<Company> llamarTodos();
    Company actualizar(Long id, Company company);
    void eliminar(Long id);
    
}
