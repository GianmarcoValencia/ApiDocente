package com.valencia.apiDocentes.controller;

import com.valencia.apiDocentes.entities.Docente;
import com.valencia.apiDocentes.exceptions.ResourceNotFoundException;
import com.valencia.apiDocentes.service.DocenteService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/docentes")
public class DocenteController {

    private final DocenteService service;

    public DocenteController(DocenteService service) {
        this.service = service;
    }

    // LISTAR NORMAL O PAGINADO
    @GetMapping
    public ResponseEntity<?> listar(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        if (page != null && size != null) {
            Page<Docente> p = service.paginar(page, size);
            return ResponseEntity.ok(p);
        }
        return ResponseEntity.ok(service.listarTodos());
    }

    // OBTENER POR ID (NO OPTIONAL EN EL CONTROLADOR)
    @GetMapping("/{id}")
    public ResponseEntity<Docente> obtener(@PathVariable Long id) {
        Docente docente = service.obtenerPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Docente no encontrado con id " + id));
        return ResponseEntity.ok(docente);
    }

    // CREAR
    @PostMapping
    public ResponseEntity<Docente> crear(@Valid @RequestBody Docente docente) {
        return ResponseEntity.ok(service.crear(docente));
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<Docente> actualizar(@PathVariable Long id, @Valid @RequestBody Docente docente) {
        return ResponseEntity.ok(service.actualizar(id, docente));
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // POR CIUDAD
    @GetMapping("/ciudad/{ciudad}")
    public ResponseEntity<List<Docente>> porCiudad(@PathVariable String ciudad) {
        return ResponseEntity.ok(service.listarPorCiudad(ciudad));
    }

    // POR EXPERIENCIA
    @GetMapping("/experiencia/{anios}")
    public ResponseEntity<List<Docente>> porExperiencia(@PathVariable int anios) {
        return ResponseEntity.ok(service.listarPorExperiencia(anios));
    }

    // EDAD PROMEDIO
    @GetMapping("/edad-promedio")
    public ResponseEntity<Double> edadPromedio() {
        return ResponseEntity.ok(service.edadPromedio());
    }
}
