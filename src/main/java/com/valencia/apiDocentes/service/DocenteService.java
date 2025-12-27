package com.valencia.apiDocentes.service;

import com.valencia.apiDocentes.entities.Docente;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface DocenteService {

    List<Docente> listarTodos();

    Optional<Docente> obtenerPorId(Long id); // <-- CAMBIO IMPORTANTE

    Docente crear(Docente docente);

    Docente actualizar(Long id, Docente docente);

    void eliminar(Long id);

    List<Docente> listarPorCiudad(String ciudad);

    List<Docente> listarPorExperiencia(int minimoAnios);

    double edadPromedio();

    Page<Docente> paginar(int page, int size);
}
