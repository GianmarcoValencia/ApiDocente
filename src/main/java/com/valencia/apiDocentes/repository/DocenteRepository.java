package com.valencia.apiDocentes.repository;

import com.valencia.apiDocentes.entities.Docente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocenteRepository extends JpaRepository<Docente, Long> {

    List<Docente> findByCiuDocente(String ciuDocente);

    List<Docente> findByTiempoServicioGreaterThanEqual(int tiempoServicio);

    Page<Docente> findAll(Pageable pageable);

    boolean existsByEmailDocente(String emailDocente);

}
