package com.valencia.apiDocentes.config;

import com.valencia.apiDocentes.entities.Docente;
import com.valencia.apiDocentes.repository.DocenteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final DocenteRepository repo;

    public DataLoader(DocenteRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) throws Exception {

        // Verifica si ya se insertaron los 20 docentes del DataLoader
        boolean yaInsertado = repo.existsByEmailDocente("ana.mendoza@gmail.com");

        if (yaInsertado) {
            System.out.println("DataLoader: Registros iniciales YA agregados. No se insertará nada.");
            return;
        }

        System.out.println("DataLoader: Insertando 20 docentes adicionales...");

        List<Docente> lista = List.of(
                new Docente(null, "Ana Mendoza", "Av. Miraflores 120", "Lima", "ana.mendoza@gmail.com", LocalDate.of(1988, 2, 14), 10),
                new Docente(null, "Luis Torres", "Jr. Grau 450", "Cusco", "luis.torres@gmail.com", LocalDate.of(1985, 6, 10), 15),
                new Docente(null, "Marco Ruiz", "Av. Arequipa 2020", "Lima", "marco.ruiz@gmail.com", LocalDate.of(1990, 5, 22), 8),
                new Docente(null, "Sofía Rivas", "Av. 28 de Julio 330", "Arequipa", "sofia.rivas@gmail.com", LocalDate.of(1992, 7, 1), 5),
                new Docente(null, "Pedro Salazar", "Jr. Moquegua 140", "Tacna", "pedro.salazar@gmail.com", LocalDate.of(1977, 11, 9), 20),
                new Docente(null, "Carla López", "Av. La Marina 800", "Lima", "carla.lopez@gmail.com", LocalDate.of(1989, 3, 18), 11),
                new Docente(null, "Jorge Medina", "Av. Collasuyo 98", "Cusco", "jorge.medina@gmail.com", LocalDate.of(1981, 9, 12), 18),
                new Docente(null, "Patricia Ramos", "Jr. Libertad 200", "Puno", "patricia.ramos@gmail.com", LocalDate.of(1986, 1, 30), 14),
                new Docente(null, "José Salas", "Av. Socabaya 300", "Arequipa", "jose.salas@gmail.com", LocalDate.of(1979, 8, 25), 22),
                new Docente(null, "Lucía Castro", "Jr. Amazonas 120", "Chiclayo", "lucia.castro@gmail.com", LocalDate.of(1993, 12, 5), 6),
                new Docente(null, "Daniel Paredes", "Av. Primavera 150", "Lima", "daniel.paredes@gmail.com", LocalDate.of(1987, 10, 10), 13),
                new Docente(null, "Rosa Pérez", "Calle Lima 50", "Ayacucho", "rosa.perez@gmail.com", LocalDate.of(1984, 2, 28), 16),
                new Docente(null, "Miguel Angel", "Av. San Martín 160", "Cusco", "miguel.angel@gmail.com", LocalDate.of(1982, 3, 21), 19),
                new Docente(null, "Claudia Yupanqui", "Calle Grau 240", "Tacna", "claudia.yupanqui@gmail.com", LocalDate.of(1991, 4, 17), 7),
                new Docente(null, "Federico Ramos", "Av. La Paz 500", "Arequipa", "federico.ramos@gmail.com", LocalDate.of(1975, 5, 2), 25),
                new Docente(null, "Andrea Castillo", "Jr. Pizarro 190", "Lima", "andrea.castillo@gmail.com", LocalDate.of(1995, 7, 20), 4),
                new Docente(null, "Enrique Gonzales", "Av. Los Incas 320", "Cusco", "enrique.gonzales@gmail.com", LocalDate.of(1983, 6, 6), 17),
                new Docente(null, "Juana Huamán", "Calle Cusco 120", "Puno", "juana.huaman@gmail.com", LocalDate.of(1988, 9, 9), 12),
                new Docente(null, "Ricardo Valdez", "Av. Salaverry 400", "Lima", "ricardo.valdez@gmail.com", LocalDate.of(1990, 11, 11), 8),
                new Docente(null, "Esther Sánchez", "Av. Los Próceres 210", "Chiclayo", "esther.sanchez@gmail.com", LocalDate.of(1986, 1, 1), 14)
        );

        repo.saveAll(lista);

        System.out.println("DataLoader: Inserción completada exitosamente.");
    }
}
