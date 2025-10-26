package ar.edu.unnoba.pdyc2025.eventservice.model;

import ar.edu.unnoba.pdyc2025.eventservice.model.enums.EstadoEvento;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="eventos")
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(length = 1000)
    private String descripcion;

    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    private EstadoEvento estado = EstadoEvento.TENTATIVE;

    @ElementCollection
    @CollectionTable(
            name = "evento_artistas",
            joinColumns = @JoinColumn(name = "evento_id"))
    @Column(name = "artista_id")
    private Set<Long> artistasIds = new HashSet<>();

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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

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

}