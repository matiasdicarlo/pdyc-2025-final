package ar.edu.unnoba.pdyc2025.eventservice.service;

import ar.edu.unnoba.pdyc2025.eventservice.client.ArtistClient;
import ar.edu.unnoba.pdyc2025.eventservice.dto.ArtistaDTO;
import ar.edu.unnoba.pdyc2025.eventservice.dto.EventoNotificacionDTO;
import ar.edu.unnoba.pdyc2025.eventservice.exception.RecursoNoEncontradoExeption;
import ar.edu.unnoba.pdyc2025.eventservice.exception.RestriccionesExeption;
import ar.edu.unnoba.pdyc2025.eventservice.model.Evento;
import ar.edu.unnoba.pdyc2025.eventservice.model.enums.EstadoEvento;
import ar.edu.unnoba.pdyc2025.eventservice.repository.EventoRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Service
public class EventoServiceImp implements EventoService {

    private final EventoRepository eventoRepository;
    private final ArtistClient artistClient;

    private RestTemplate restTemplate;

    @Autowired
    public EventoServiceImp(EventoRepository eventoRepository, ArtistClient artistClient, RestTemplate restTemplate) {
        this.eventoRepository = eventoRepository;
        this.artistClient = artistClient;
        this.restTemplate = restTemplate;
    }


    // obtener todos los eventos, con opción de filtrar por estado
    @Override
    public List<Evento> getAll(EstadoEvento state) {
        if (state != null) {
            return eventoRepository.findByEstado(state);
        } else {
            return eventoRepository.findAll();
        }

    }

    // obtener un evento por su ID
    @Override
    public Evento getById(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExeption("Evento no encontrado"));
    }

    // crear un nuevo evento (siempre en estado TENTATIVE)
    @Override
    public Evento create(Evento event) {
        event.setEstado(EstadoEvento.TENTATIVE);
        return eventoRepository.save(event);
    }

    // actualizar un evento si está en estado TENTATIVE
    @Override
    public Evento update(Long id, Evento updated) {
        Evento evento = getById(id);
        if (evento.getEstado() != EstadoEvento.TENTATIVE)
            throw new RestriccionesExeption("Solo los eventos tentativos pueden modificarse.");

        evento.setNombre(updated.getNombre());
        evento.setDescripcion(updated.getDescripcion());
        evento.setFecha(updated.getFecha());
        return eventoRepository.save(evento);
    }

    // eliminar un evento solo si está en estado TENTATIVE
    @Override
    public void delete(Long id) {
        Evento evento = getById(id);
        if (evento.getEstado() != EstadoEvento.TENTATIVE)
            throw new RestriccionesExeption("Solo los eventos tentativos pueden eliminarse.");
        eventoRepository.delete(evento);
    }

    // agregar un artista a un evento TENTATIVE
    @Override
    public Evento addArtista(Long eventoId, Long artistaId) {
        Evento evento = getById(eventoId);
        if (evento.getEstado() != EstadoEvento.TENTATIVE)
            throw new RestriccionesExeption("Solo los eventos tentativos pueden modificarse.");

        // Llamo al Artist Service para validar artista
        ArtistaDTO artista = artistClient.getById(artistaId);
        if (!artista.isActivo())
            throw new RestriccionesExeption("No se puede asignar un artista inactivo.");

        evento.getArtistasIds().add(artistaId);
        Evento updated = eventoRepository.save(evento);
        artistClient.addEventToArtist(artistaId, eventoId);
        return updated;
    }


    // quitar un artista de un evento TENTATIVE
    @Override
    public Evento removeArtist(Long eventoId, Long artistaId) {
        Evento evento = getById(eventoId);
        if (evento.getEstado() != EstadoEvento.TENTATIVE)
            throw new RestriccionesExeption("Solo los eventos tentativos pueden modificarse.");
        // eliminar el artista por ID
        if (!evento.getArtistasIds().contains(artistaId)) {
            throw new RecursoNoEncontradoExeption("El artista no está asignado a este evento.");
        }
        ArtistaDTO artista = artistClient.getById(artistaId);
        evento.getArtistasIds().remove(artistaId);
        artistClient.removeEventToArtist(artistaId, eventoId);
        return eventoRepository.save(evento);
    }

    // confirmar un evento (debe tener fecha futura)
    @Override
    public Evento confirmar(Long id) {
        Evento evento = getById(id);
        if (evento.getFecha().isBefore(LocalDate.now()))
            throw new RestriccionesExeption("No se puede confirmar un evento con fecha pasada.");
        evento.setEstado(EstadoEvento.CONFIRMED);
        eventoRepository.save(evento);
        //Notificaciones
        this.enviarNotificacion(evento);
        return evento;
    }

    // reprogramar un evento confirmado o reprogramado, con nueva fecha futura
    @Override
    public Evento reprogramar(Long id, LocalDate nuevaFecha) {
        Evento evento = getById(id);
        if ((evento.getEstado() != EstadoEvento.CONFIRMED && evento.getEstado() != EstadoEvento.RESCHEDULED)
                || evento.getFecha().isBefore(LocalDate.now()))
            throw new RestriccionesExeption("Solo se pueden reprogramar eventos futuros confirmados o reprogramados.");
        if (nuevaFecha.isBefore(LocalDate.now()))
            throw new RestriccionesExeption("La nueva fecha debe ser futura.");
        evento.setFecha(nuevaFecha);
        evento.setEstado(EstadoEvento.RESCHEDULED);
        eventoRepository.save(evento);
        //Notificaciones
        this.enviarNotificacion(evento);
        return evento;
    }


    // cancelar un evento confirmado o reprogramado
    @Override
    public Evento cancelar(Long id) {
        Evento evento = getById(id);
        if (evento.getEstado() != EstadoEvento.CONFIRMED && evento.getEstado() != EstadoEvento.RESCHEDULED)
            throw new RestriccionesExeption("Solo se pueden cancelar eventos confirmados o reprogramados.");
        evento.setEstado(EstadoEvento.CANCELLED);
        eventoRepository.save(evento);
        //Notificaciones
        this.enviarNotificacion(evento);
        return evento;
    }

    // obtener numero total de eventos
    public Long getnumber(){
        Long cantidad= eventoRepository.count();
        return cantidad;
    }

    // enviar notificaciones a usuarios de cambios en un evento
    public void enviarNotificacion(Evento evento) {
        EventoNotificacionDTO dto = new EventoNotificacionDTO();
        dto.setId(evento.getId());
        dto.setNombre(evento.getNombre());
        dto.setFecha(evento.getFecha());
        dto.setEstado(evento.getEstado().name());
        dto.setCantidadArtistas(evento.getArtistasIds().size());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<EventoNotificacionDTO> request = new HttpEntity<>(dto, headers);
        try {
            restTemplate.postForEntity("http://notification-service/notificaciones/evento", request, Void.class);
            System.out.println("Notificación enviada correctamente");
        } catch (Exception e) {
            System.err.println("Error al enviar notificación: " + e.getMessage());
        }
    }

}

