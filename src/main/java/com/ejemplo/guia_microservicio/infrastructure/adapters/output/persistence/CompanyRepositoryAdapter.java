package com.ejemplo.guia_microservicio.infrastructure.adapters.output.persistence;

import com.ejemplo.guia_microservicio.application.ports.output.CompanyRepositoryPort;
import com.ejemplo.guia_microservicio.domain.model.Company;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Adaptador de persistencia para la entidad Company.
 * Implementa el puerto de salida para interactuar con la base de datos u otros mecanismos de almacenamiento.
 * En la arquitectura hexagonal, los adaptadores de salida traducen las operaciones definidas en
 * los puertos de salida a acciones concretas sobre la capa de datos.
 * 
 * Los adaptadores permiten conectar la lógica de negocio con tecnolgías externas (bases de datos, servicios externos, etc.)
 */
@Repository
public class CompanyRepositoryAdapter implements CompanyRepositoryPort {

    /**
     * Almacén en memria para las compañias. Aquí se conectaría a la base de datos en una implementación real.
     */

    private final Map<Long, Company> companyStore = new HashMap<>();
    /**
     * Contador simple para generar IDs únicos para las compañias.
     */
    private Long idCounter = 1L;

    /**
     * Guarda una nueva Compañia en el almacén.
     */
    @Override
    public Company guardar(Company company) {
        company.setId(idCounter++);
        companyStore.put(company.getId(), company);
        return company;
    }

    /**
     * Encuentra una Compañia por su ID.
     */
    @Override
    public Company encontrarPorId(Long id) {
        return companyStore.get(id);
    }

    /**
     * Encuentra todas las Compañias.
     */
    @Override
    public List<Company> encontrarTodos() {
        return new ArrayList<>(companyStore.values());
    }

    /**
     * Actualiza una Compañia existente.
     */
    @Override
    public Company actualizar(Long id, Company company) {
        if (companyStore.containsKey(id)) {
            company.setId(id);
            companyStore.put(id, company);
            return company;
        }
        return null; // O lanzar una excepción si la compañía no existe
    }

    /**
     * Elimina una Compañia por su ID.
     */
    @Override
    public void eliminar(Long id) {
        companyStore.remove(id);
    }
}
