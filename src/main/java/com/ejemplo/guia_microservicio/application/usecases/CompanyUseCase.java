package com.ejemplo.guia_microservicio.application.usecases;

import com.ejemplo.guia_microservicio.application.ports.output.CompanyRepositoryPort;
import com.ejemplo.guia_microservicio.application.ports.input.CompanyInputPort;
import com.ejemplo.guia_microservicio.domain.model.Company;

import org.springframework.stereotype.Service;

import java.util.List;

//import lombok.RequiredArgsConstructor;

/**
 * Caso de uso para la entidad Company.
 * Implementa la lógica del negocio y orquesta las operaciones entre los puertos de entrada y salida.
 * En la arquitectura hexagonal, los casos de uso representan las acciones específicas que la aplicación puede
 * realizar, utilizando los puertos definidos para interactuar con el mundo exterior y la capa de datos.
 * Son el corazón de la lógica de negocio de la aplicación y definen como se resuelven
 * las acciones solicitadas por los puertos de entrada.
 */

//@RequiredArgsConstructor
@Service
public class CompanyUseCase implements CompanyInputPort {

    private final CompanyRepositoryPort companyRepositoryPort;

    /**
     * El caso de uso recibe el puerto de salida como dependencia a través del constructor.
     * Permite que el caso de uso utilice el puerto de salida para realizar operaciones relacionadas con la entidad Company.
     */
    public CompanyUseCase(CompanyRepositoryPort companyRepositoryPort) {
        this.companyRepositoryPort = companyRepositoryPort;
    }

    /**
     * Crea una nueva Compañia usando el puerto de salida.
     */
    @Override
    public Company crear(Company company) {
        return companyRepositoryPort.guardar(company);
    }

    /**
     * Obtiene una compañia por su ID usando el puerto de salida
     */
    @Override
    public Company llamarPorId(Long Id) {
        return companyRepositoryPort.encontrarPorId(Id);
    }

    /**
     * Obtiene todas las compañias usando el puerto de salida
     */
    @Override
    public List<Company> llamarTodos() {
        return companyRepositoryPort.encontrarTodos();
    }

    /**
     * Actualiza una compañia existente usando el puerto de salida
     */
    @Override
    public Company actualizar(Long id, Company company) {
        return companyRepositoryPort.actualizar(id, company);
    }

    /**
     * Elimina una compañia por su ID usando el puerto de salida.
     */
    @Override
    public void eliminar(Long id) {
        companyRepositoryPort.eliminar(id);
    }

    
}
