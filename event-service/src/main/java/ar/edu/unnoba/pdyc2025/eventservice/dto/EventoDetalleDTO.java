package ar.edu.unnoba.pdyc2025.eventservice.dto;

import ar.edu.unnoba.pdyc2025.eventservice.model.enums.EstadoEvento;

import java.time.LocalDate;
import java.util.List;

public class EventoDetalleDTO {

    private String nombre;
    private String descripcion;
    private LocalDate fecha;
    private EstadoEvento estado;
    private List<String> artistas;

    public EventoDetalleDTO(String nombre, String descripcion, LocalDate fecha, EstadoEvento estado, List<String> artistas) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
        this.artistas = artistas;
    }


    public String getNombre() { return nombre; }

    public String getDescripcion() { return descripcion; }

    public LocalDate getFecha() { return fecha; }

    public EstadoEvento getEstado() { return estado; }

    public List<String> getArtistas() { return artistas; }
}
