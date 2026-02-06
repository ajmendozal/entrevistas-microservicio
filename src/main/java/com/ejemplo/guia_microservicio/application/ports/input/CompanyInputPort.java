package com.ejemplo.guia_microservicio.application.ports.input;

import com.ejemplo.guia_microservicio.domain.model.Company;

import java.util.List;

/**
 * Puerto de entrada para la entidad Company.
 * Define las operaciones que se pueden realizar sobre la entidad Company.
 * En la arquitectura hexagonal, los puertos de entrada representan las acciones que pueden ser
 * solicitadas desde el exterior, por ejemplo, desde un controlador REST.
 */
public interface CompanyInputPort {

    Company crear(Company company);
    Company llamarPorId(Long id);
    List<Company> llamarTodos();
    Company actualizar(Long id, Company company);
    void eliminar(Long id);
    
}
