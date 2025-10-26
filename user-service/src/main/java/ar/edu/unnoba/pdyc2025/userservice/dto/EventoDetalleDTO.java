package ar.edu.unnoba.pdyc2025.userservice.dto;

import ar.edu.unnoba.pdyc2025.userservice.model.enums.EstadoEvento;

import java.time.LocalDate;
import java.util.List;

public class EventoDetalleDTO {

    private String nombre;
    private LocalDate fecha;
    private EstadoEvento estado;
    private List<String> artistas;

    public EventoDetalleDTO(String nombre, LocalDate fecha, EstadoEvento estado, List<String> artistas) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.estado = estado;
        this.artistas = artistas;
    }


    public String getNombre() { return nombre; }


    public LocalDate getFecha() { return fecha; }

    public EstadoEvento getEstado() { return estado; }

    public List<String> getArtistas() { return artistas; }
}
