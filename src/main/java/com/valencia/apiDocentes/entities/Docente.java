package com.valencia.apiDocentes.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "docentes")
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDocente;

    @NotBlank(message = "El nombre es obligatorio")
    private String nomDocente;

    @NotBlank(message = "La dirección es obligatoria")
    private String dirDocente;

    @NotBlank(message = "La ciudad es obligatoria")
    private String ciuDocente;

    @Email(message = "Formato de email inválido")
    @NotBlank(message = "El email es obligatorio")
    private String emailDocente;

    @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
    private LocalDate fecNacimiento;

    @Min(value = 0, message = "El tiempo de servicio no puede ser negativo")
    private int tiempoServicio;

    // --- Constructor vacío (OBLIGATORIO) ---
    public Docente() {}

    // --- Constructor con todos los parámetros ---
    public Docente(Long idDocente, String nomDocente, String dirDocente,
                   String ciuDocente, String emailDocente,
                   LocalDate fecNacimiento, int tiempoServicio) {
        this.idDocente = idDocente;
        this.nomDocente = nomDocente;
        this.dirDocente = dirDocente;
        this.ciuDocente = ciuDocente;
        this.emailDocente = emailDocente;
        this.fecNacimiento = fecNacimiento;
        this.tiempoServicio = tiempoServicio;
    }

    // --- GETTERS & SETTERS ---
    public Long getIdDocente() {
        return idDocente;
    }

    public void setIdDocente(Long idDocente) {
        this.idDocente = idDocente;
    }

    public String getNomDocente() {
        return nomDocente;
    }

    public void setNomDocente(String nomDocente) {
        this.nomDocente = nomDocente;
    }

    public String getDirDocente() {
        return dirDocente;
    }

    public void setDirDocente(String dirDocente) {
        this.dirDocente = dirDocente;
    }

    public String getCiuDocente() {
        return ciuDocente;
    }

    public void setCiuDocente(String ciuDocente) {
        this.ciuDocente = ciuDocente;
    }

    public String getEmailDocente() {
        return emailDocente;
    }

    public void setEmailDocente(String emailDocente) {
        this.emailDocente = emailDocente;
    }

    public LocalDate getFecNacimiento() {
        return fecNacimiento;
    }

    public void setFecNacimiento(LocalDate fecNacimiento) {
        this.fecNacimiento = fecNacimiento;
    }

    public int getTiempoServicio() {
        return tiempoServicio;
    }

    public void setTiempoServicio(int tiempoServicio) {
        this.tiempoServicio = tiempoServicio;
    }
}
