package com.ejemplo.guia_microservicio.infrastructure.adapters.input.rest;


import com.ejemplo.guia_microservicio.application.ports.input.CompanyInputPort;
import com.ejemplo.guia_microservicio.domain.model.Company;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
/**
 * Adaptador de entrada REST para la entidad Company.
 * Expone los endpints REST que permiten interactuar con la aplicación desde el exterior.
 * En la arquitectura hexagonal, los adaptadores de entrada traducen las solicitudes externas
 * (HTTP, eventos, etc.) a acciones sobre los puertos de entrada de la aplicación.
 */
@RestController
@RequestMapping("/companies")
public class CompanyController {

    private final CompanyInputPort companyInputPort;

    /**
     * El adaptador recibe el puerto de entrada como dependencia, generalmente a través de la inyección de dependencias.
     * Permite que el adaptador utilice el puerto de entrada para manejar las solicitudes relacionadas con la entidad Company.
     * Permitiendo desacoplar la capa web de la lógica de negocio.
     */
    public CompanyController(CompanyInputPort companyInputPort) {
        this.companyInputPort = companyInputPort;
    }

    /**
     * Endpoint para crear una nueva Compañia.
     */
    @PostMapping
    public ResponseEntity<Company> crearCompañia(@RequestBody Company company) {
        Company creada = companyInputPort.crear(company);
        return new ResponseEntity<>(creada, HttpStatus.CREATED);
    }

    /**
     * Endpoint para obtener una Compañia por su ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Company> obtenerCompañiaPorId(@PathVariable Long id) {
        Company company = companyInputPort.llamarPorId(id);
        return new ResponseEntity<>(company, HttpStatus.OK);
    }

    /**
     * Endpoint para obtener todas las Compañias.
     */
    @GetMapping
    public ResponseEntity<List<Company>> obtenerTodasLasCompañias() {
        List<Company> companies = companyInputPort.llamarTodos();
        return new ResponseEntity<>(companies, HttpStatus.OK);
    }

    /**
     * Endpoint para actualizar una Compañia existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Company> actualizarCompañia(@PathVariable Long id, @RequestBody Company company) {
        Company actualizada = companyInputPort.actualizar(id, company);
        return new ResponseEntity<>(actualizada, HttpStatus.OK);
    }

    /**
     * Endpoint para eliminar una Compañia por su ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCompañia(@PathVariable Long id) {
        companyInputPort.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    
}
