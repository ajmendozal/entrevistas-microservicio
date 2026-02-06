package com.ejemplo.guia_microservicio.application.ports.output;

import com.ejemplo.guia_microservicio.domain.model.Company;

import java.util.List;

/**
 * Puerto de salida para la entidad Company.
 * Defina las operaciones que la aplicación necesita para acceder a los datos de Company.
 * En la arquitectura hexagonal, los puertos de salida permiten abstraer la lógia de acceso a datos,
 * facilitando el cambio de tecnologías de almacenamiento sin afectar la lógica de negocio.
 */
public interface CompanyRepositoryPort {

    Company guardar(Company company);
    Company encontrarPorId(Long id);
    List<Company> encontrarTodos();
    Company actualizar(Long id, Company company);
    void eliminar(Long id);
    
}
