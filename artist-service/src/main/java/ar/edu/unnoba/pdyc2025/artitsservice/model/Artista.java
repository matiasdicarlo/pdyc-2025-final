package ar.edu.unnoba.pdyc2025.artitsservice.model;


import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="artistas")
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    private boolean activo = true;

    @ElementCollection
    @CollectionTable(name = "artista_eventos", joinColumns = @JoinColumn(name = "artista_id"))
    @Column(name = "evento_id")
    private Set<Long> eventosIds = new HashSet<>();


    @ElementCollection
    @CollectionTable(name = "artista_seguidores", joinColumns = @JoinColumn(name = "artista_id"))
    @Column(name = "user_id")
    private Set<Long> seguidoresIds = new HashSet<>();

    public String getNombre() {
        return nombre;
    }

    public Genre getGenre() {
        return genre;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Long> getEventosIds() {
        return eventosIds;
    }

    public void setEventosIds(Set<Long> eventosIds) {
        this.eventosIds = eventosIds;
    }

    public Set<Long> getSeguidoresIds() {
        return seguidoresIds;
    }

    public void setSeguidoresIds(Set<Long> seguidoresIds) {
        this.seguidoresIds = seguidoresIds;
    }
}
