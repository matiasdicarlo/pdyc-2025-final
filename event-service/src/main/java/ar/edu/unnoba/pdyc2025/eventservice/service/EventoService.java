package ar.edu.unnoba.pdyc2025.eventservice.service;

import ar.edu.unnoba.pdyc2025.eventservice.model.Evento;
import ar.edu.unnoba.pdyc2025.eventservice.model.enums.EstadoEvento;

import java.time.LocalDate;
import java.util.List;

public interface EventoService {
    public List<Evento> getAll(EstadoEvento state);
    public Long getnumber();
    public Evento getById(Long id);
    public Evento create(Evento event);
    public Evento update(Long id, Evento updated);
    public void delete(Long id);
    public Evento addArtista(Long eventoId, Long artistaId);
    public Evento removeArtist(Long eventoId, Long artistaId);
    public Evento confirmar(Long id);
    public Evento reprogramar(Long id, LocalDate nuevaFecha);
    public void enviarNotificacion(Evento evento);
    public Evento cancelar(Long id);
}
