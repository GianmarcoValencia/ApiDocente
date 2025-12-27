package com.valencia.apiDocentes.service.impl;

import com.valencia.apiDocentes.exceptions.ResourceNotFoundException;
import com.valencia.apiDocentes.entities.Docente;
import com.valencia.apiDocentes.repository.DocenteRepository;
import com.valencia.apiDocentes.service.DocenteService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

@Service
public class DocenteServiceImpl implements DocenteService {

    private final DocenteRepository repo;

    public DocenteServiceImpl(DocenteRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Docente> listarTodos() {
        return repo.findAll();
    }

    @Override
    public Optional<Docente> obtenerPorId(Long id) {
        return repo.findById(id);  // <-- Ahora retorna Optional
    }

    @Override
    public Docente crear(Docente docente) {
        return repo.save(docente);
    }

    @Override
    public Docente actualizar(Long id, Docente docente) {
        Docente existente = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Docente con id " + id + " no encontrado"));

        existente.setNomDocente(docente.getNomDocente());
        existente.setDirDocente(docente.getDirDocente());
        existente.setCiuDocente(docente.getCiuDocente());
        existente.setEmailDocente(docente.getEmailDocente());
        existente.setFecNacimiento(docente.getFecNacimiento());
        existente.setTiempoServicio(docente.getTiempoServicio());

        return repo.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Docente con id " + id + " no encontrado");
        }
        repo.deleteById(id);
    }

    @Override
    public List<Docente> listarPorCiudad(String ciudad) {
        return repo.findByCiuDocente(ciudad);
    }

    @Override
    public List<Docente> listarPorExperiencia(int minimoAnios) {
        return repo.findByTiempoServicioGreaterThanEqual(minimoAnios);
    }

    @Override
    public double edadPromedio() {
        List<Docente> todos = repo.findAll();

        OptionalDouble avg = todos.stream()
                .mapToDouble(d -> {
                    LocalDate nacimiento = d.getFecNacimiento();
                    if (nacimiento == null) return 0;
                    return Period.between(nacimiento, LocalDate.now()).getYears();
                })
                .filter(e -> e > 0)
                .average();

        return avg.orElse(0.0);
    }

    @Override
    public Page<Docente> paginar(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}
