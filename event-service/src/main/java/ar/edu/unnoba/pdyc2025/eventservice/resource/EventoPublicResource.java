package ar.edu.unnoba.pdyc2025.eventservice.resource;

import ar.edu.unnoba.pdyc2025.eventservice.client.ArtistClient;
import ar.edu.unnoba.pdyc2025.eventservice.exception.RestriccionesExeption;
import ar.edu.unnoba.pdyc2025.eventservice.model.Evento;
import ar.edu.unnoba.pdyc2025.eventservice.model.enums.EstadoEvento;
import ar.edu.unnoba.pdyc2025.eventservice.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/events")
public class EventoPublicResource {
    private EventoService eventoService;
    private ArtistClient artistClient;

    @Autowired
    public EventoPublicResource(EventoService eventoService, ArtistClient artistClient) {
        this.eventoService = eventoService;
        this.artistClient = artistClient;
    }

    //Endpoints publicos
    //GET /events/upcoming - Devuelve todos los eventos vigentes (CONFIRMED/RESCHEDULED y fecha > hoy)
    @GetMapping("/upcoming")
    public List<Evento> eventosProximos() {
        LocalDate hoy = LocalDate.now();
        List<Evento> todos = eventoService.getAll(null);
        List<Evento> proximos = new ArrayList<>();
        for (Evento e : todos) {
            if ((e.getEstado() == EstadoEvento.CONFIRMED || e.getEstado() == EstadoEvento.RESCHEDULED) && e.getFecha().isAfter(hoy)) {
                proximos.add(e);
            }
        }
        return proximos;
    }
    //GET /events/{id} - Devuelve info de un evento específico solo si es vigente
    @GetMapping("/{id}")
    public ResponseEntity<Evento> getEventoVigente(@PathVariable Long id) {
        Evento evento = eventoService.getById(id);
        LocalDate hoy = LocalDate.now();
        if ((evento.getEstado() == EstadoEvento.CONFIRMED || evento.getEstado() == EstadoEvento.RESCHEDULED) && evento.getFecha().isAfter(hoy)) {
            return ResponseEntity.ok(evento);
        } else {
            throw new RestriccionesExeption("Evento no vigente");
        }
    }
}