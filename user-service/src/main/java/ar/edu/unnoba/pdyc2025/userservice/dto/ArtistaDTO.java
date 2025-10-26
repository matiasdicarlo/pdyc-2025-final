package ar.edu.unnoba.pdyc2025.userservice.dto;

import java.util.Set;

public class ArtistaDTO {

    private Long id;
    private String nombre;
    private String genre;
    private boolean activo;

    private Set<Long> eventosIds;

    public ArtistaDTO() {}


    public ArtistaDTO(Long id, String nombre, String genre, boolean activo, Set<Long> eventosIds) {
        this.id = id;
        this.nombre = nombre;
        this.genre = genre;
        this.activo = activo;
        this.eventosIds = eventosIds;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Set<Long> getEventosIds() {
        return eventosIds;
    }

    public void setEventos(Set<Long> eventos) {
        this.eventosIds = eventos;
    }
}
