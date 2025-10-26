package ar.edu.unnoba.pdyc.notificationservice.dto;

import ar.edu.unnoba.pdyc.notificationservice.model.enums.EstadoEvento;

import java.time.LocalDate;



    public class EventoDTO {
        private Long id;
        private String nombre;
        private LocalDate fecha;
        private EstadoEvento estado;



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
