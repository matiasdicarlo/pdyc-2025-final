package ar.edu.unnoba.pdyc2025.artitsservice.dto;

import ar.edu.unnoba.pdyc2025.artitsservice.model.Genre;

import java.util.Set;

public class ArtistaDTO {
    private Long id;
    private String nombre;
    private Genre genero;
    private boolean activo;

    private Set<Long> eventosIds;

    public ArtistaDTO() {}

    public ArtistaDTO(Long id, String nombre, Genre genero, boolean activo, Set<Long> eventosIds ) {
        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.activo = activo;
        this.eventosIds= eventosIds;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public Genre getGenero() { return genero; }
    public boolean isActivo() { return activo; }

    public Set<Long> getEventosIds() {
        return eventosIds;
    }

    public void setEventosIds(Set<Long> eventosIds) {
        this.eventosIds = eventosIds;
    }
}
