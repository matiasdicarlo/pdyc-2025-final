package ar.edu.unnoba.pdyc2025.userservice.dto;

import ar.edu.unnoba.pdyc2025.userservice.model.enums.EstadoEvento;

import java.time.LocalDate;
import java.util.Set;

public class EventoDTO {
    private Long id;
    private String nombre;
    private LocalDate fecha;
    private EstadoEvento estado;

    private Set<Long> artistasIds;

    public EventoDTO() {

    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public EstadoEvento getEstado() {
        return estado;
    }

    public void setEstado(EstadoEvento estado) {
        this.estado = estado;
    }

    public Set<Long> getArtistasIds() {
        return artistasIds;
    }

    public void setArtistasIds(Set<Long> artistasIds) {
        this.artistasIds = artistasIds;
    }

    @Override
    public String toString() {
        return "EventoDTO{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", fecha=" + fecha +
                ", estado='" + estado + '\'' +
                '}';
    }

}
