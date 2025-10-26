package ar.edu.unnoba.pdyc2025.eventservice.dto;

import java.time.LocalDate;

public class EventoNotificacionDTO {
        private Long id;
        private String nombre;
        private LocalDate fecha;
        private String estado;
        private Integer cantidadArtistas;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public LocalDate getFecha() { return fecha; }
        public void setFecha(LocalDate fecha) { this.fecha = fecha; }

        public String getEstado() { return estado; }
        public void setEstado(String estado) { this.estado = estado; }

        public Integer getCantidadArtistas() { return cantidadArtistas; }
        public void setCantidadArtistas(Integer cantidadArtistas) { this.cantidadArtistas = cantidadArtistas; }

        @Override
        public String toString() {
            return "EventoDTO{" +
                    "id=" + id +
                    ", nombre='" + nombre + '\'' +
                    ", fecha=" + fecha +
                    ", estado='" + estado + '\'' +
                    ", cantidadArtistas=" + cantidadArtistas +
                    '}';
        }

    }