package ar.edu.unnoba.pdyc2025.eventservice.dto;

import ar.edu.unnoba.pdyc2025.eventservice.model.enums.EstadoEvento;

import java.time.LocalDate;
import java.util.Set;

public class EventoDTO {
    private Long id;
    private String nombre;
    private LocalDate fecha;
    private EstadoEvento estado;

    private Set<Long> artistasIds;
    private int cantidadArtistas;

    public EventoDTO(String nombre, LocalDate fecha, EstadoEvento estado, int cantidadArtistas, Long id, Set<Long> artistasIds) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.estado = estado;
        this.cantidadArtistas = cantidadArtistas;
        this.artistasIds = artistasIds;
    }

    public Set<Long> getArtistasIds() {
        return artistasIds;
    }

    public void setArtistasIds(Set<Long> artistasIds) {
        this.artistasIds = artistasIds;
    }

    public String getNombre() { return nombre; }
    public LocalDate getFecha() { return fecha; }
    public EstadoEvento getEstado() { return estado; }
    public int getCantidadArtistas() { return cantidadArtistas; }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
