package ar.edu.unnoba.pdyc2025.eventservice.dto;

import ar.edu.unnoba.pdyc2025.eventservice.model.enums.Genre;

public class ArtistaDTO {

    private Long id;
    private String nombre;
    private String genre;
    private boolean activo;


    public ArtistaDTO() {}


    public ArtistaDTO(Long id, String nombre, String genre, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.genre = genre;
        this.activo = activo;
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
}
