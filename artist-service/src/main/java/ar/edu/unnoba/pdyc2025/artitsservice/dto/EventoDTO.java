package ar.edu.unnoba.pdyc2025.artitsservice.dto;

import ar.edu.unnoba.pdyc2025.artitsservice.model.EstadoEvento;

import java.time.LocalDate;

public class EventoDTO {
    private Long id;
    private String nombre;
    private LocalDate fecha;
    private EstadoEvento estado;

    public EventoDTO() {}

    public EventoDTO(Long id, String nombre, LocalDate fecha, EstadoEvento estado) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.estado = estado;

    }

    public String getNombre() { return nombre; }
    public LocalDate getFecha() { return fecha; }
    public EstadoEvento getEstado() { return estado; }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
