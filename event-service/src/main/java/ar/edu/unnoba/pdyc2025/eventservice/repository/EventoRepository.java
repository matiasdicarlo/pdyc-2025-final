package ar.edu.unnoba.pdyc2025.eventservice.repository;

import ar.edu.unnoba.pdyc2025.eventservice.model.Evento;
import ar.edu.unnoba.pdyc2025.eventservice.model.enums.EstadoEvento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByEstado(EstadoEvento state);

}
