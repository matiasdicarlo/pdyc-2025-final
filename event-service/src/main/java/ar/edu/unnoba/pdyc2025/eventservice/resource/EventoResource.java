package ar.edu.unnoba.pdyc2025.eventservice.resource;

import ar.edu.unnoba.pdyc2025.eventservice.client.ArtistClient;
import ar.edu.unnoba.pdyc2025.eventservice.dto.ArtistaDTO;
import ar.edu.unnoba.pdyc2025.eventservice.dto.EventoDTO;
import ar.edu.unnoba.pdyc2025.eventservice.dto.EventoDetalleDTO;
import ar.edu.unnoba.pdyc2025.eventservice.model.Evento;
import ar.edu.unnoba.pdyc2025.eventservice.model.enums.EstadoEvento;
import ar.edu.unnoba.pdyc2025.eventservice.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/admin/events")
public class EventoResource {

    private EventoService eventoService;
    private final ArtistClient artistClient;

    @Autowired
    public EventoResource(EventoService eventoService, ArtistClient artistClient) {
        this.eventoService = eventoService;
        this.artistClient = artistClient;

    }

    // GET /admin/events?state=STATE - devuelve todos los eventos, o los filtra por estado si se indica
    @GetMapping
    public ResponseEntity<List<EventoDTO>> getAll(@RequestParam(name = "state",required = false) EstadoEvento state) {
        List<Evento> eventos = eventoService.getAll(state);
        List<EventoDTO> dtoList = new ArrayList<>();
        for (Evento evento : eventos) {
            String nombre = evento.getNombre();
            LocalDate fecha = evento.getFecha();
            EstadoEvento estado = evento.getEstado();
            Long id = evento.getId();
            int cantidadArtistas = (evento.getArtistasIds() != null) ? evento.getArtistasIds().size() : 0;
            EventoDTO dto = new EventoDTO(nombre, fecha, estado, cantidadArtistas, id, evento.getArtistasIds());
            dtoList.add(dto);
        }
        return ResponseEntity.ok(dtoList);
    }

    // GET /admin/events/{id} - devuelve los datos completos de un evento por su ID
    @GetMapping("/{id}")
    public ResponseEntity<EventoDetalleDTO> getById(@PathVariable Long id) {
        Evento evento = eventoService.getById(id);
        List<String> nombresArtistas = new ArrayList<>();
        if (evento.getArtistasIds() != null) {
            for (Long artistaId : evento.getArtistasIds()) {
                ArtistaDTO artista = artistClient.getById(artistaId);
                nombresArtistas.add(artista.getNombre());
            }
        }
        EventoDetalleDTO dto = new EventoDetalleDTO(evento.getNombre(), evento.getDescripcion(), evento.getFecha(), evento.getEstado(), nombresArtistas);
        return ResponseEntity.ok(dto);
    }

    // POST /admin/events - crear un nuevo evento con estado inicial TENTATIVE
    @PostMapping
    public ResponseEntity<EventoDTO> create(@RequestBody Evento evento) {
        Evento creado = eventoService.create(evento);
        EventoDTO dto = new EventoDTO(creado.getNombre(), creado.getFecha(), creado.getEstado(), creado.getArtistasIds() != null ? creado.getArtistasIds().size() : 0, creado.getId(), creado.getArtistasIds());
        return ResponseEntity.ok(dto);
    }

    // PUT /admin/events/{id} - actualiza los detalles del evento si está en estado TENTATIVE
    @PutMapping("/{id}")
    public ResponseEntity<EventoDTO> update(@PathVariable Long id, @RequestBody Evento updated) {
        Evento eventoActualizado = eventoService.update(id, updated);
        EventoDTO dto = new EventoDTO(eventoActualizado.getNombre(), eventoActualizado.getFecha(), eventoActualizado.getEstado(), eventoActualizado.getArtistasIds() != null ? eventoActualizado.getArtistasIds().size() : 0, eventoActualizado.getId(), eventoActualizado.getArtistasIds());
        return ResponseEntity.ok(dto);
    }

    // DELETE /admin/events/{id} - eliminar el evento si está en estado TENTATIVE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        eventoService.delete(id);
    }

    // POST /admin/events/{id}/artists - agregar un artista al evento si está en estado TENTATIVE
    @PostMapping("/{id}/artists")
    public ResponseEntity<EventoDetalleDTO> addArtist(@PathVariable("id") Long id, @RequestBody AddArtistRequest body) {
        Evento evento= eventoService.addArtista(id, body.getArtistId());
        List<String> nombresArtistas = new ArrayList<>();
        if (evento.getArtistasIds() != null) {
            for (Long artistaId : evento.getArtistasIds()) {
                ArtistaDTO artista = artistClient.getById(artistaId);
                nombresArtistas.add(artista.getNombre());
            }
        }
        EventoDetalleDTO dto = new EventoDetalleDTO(evento.getNombre(), evento.getDescripcion(), evento.getFecha(), evento.getEstado(), nombresArtistas);
        return ResponseEntity.ok(dto);

    }

    // DELETE /admin/events/{id}/artist/{artistId} - quitar un artista del evento si está en estado TENTATIVE
    @DeleteMapping("/{id}/artist/{artistId}")
    public ResponseEntity<EventoDTO> removeArtist(@PathVariable Long id, @PathVariable Long artistId) {
        Evento evento = eventoService.removeArtist(id, artistId);
        EventoDTO dto = new EventoDTO(evento.getNombre(), evento.getFecha(), evento.getEstado(), evento.getArtistasIds() != null ? evento.getArtistasIds().size() : 0, evento.getId(), evento.getArtistasIds());
        return ResponseEntity.ok(dto);
    }

    // PUT /admin/events/{id}/confirmed - cambiar el estado del evento a CONFIRMED (solo si la fecha es futura)
    @PutMapping("/{id}/confirmed")
    public ResponseEntity<EventoDTO> confirm(@PathVariable Long id) {
        Evento evento = eventoService.confirmar(id);
        EventoDTO dto = new EventoDTO(evento.getNombre(), evento.getFecha(), evento.getEstado(), evento.getArtistasIds() != null ? evento.getArtistasIds().size() : 0, evento.getId(), evento.getArtistasIds());
        return ResponseEntity.ok(dto);
    }

    // PUT /admin/events/{id}/rescheduled - reprogramar el evento a una nueva fecha futura
    @PutMapping("/{id}/rescheduled")
    public ResponseEntity<EventoDTO> reschedule(@PathVariable Long id, @RequestBody Evento body) {
        Evento evento = eventoService.reprogramar(id, body.getFecha());
        EventoDTO dto = new EventoDTO(evento.getNombre(), evento.getFecha(), evento.getEstado(), evento.getArtistasIds() != null ? evento.getArtistasIds().size() : 0, evento.getId(), evento.getArtistasIds());
        return ResponseEntity.ok(dto);
    }

    // PUT /admin/events/{id}/canceled - cancelar el evento si está confirmado o reprogramado
    @PutMapping("/{id}/canceled")
    public ResponseEntity<EventoDTO> cancel(@PathVariable Long id){
        Evento evento = eventoService.cancelar(id);
        EventoDTO dto = new EventoDTO(evento.getNombre(), evento.getFecha(), evento.getEstado(), evento.getArtistasIds() != null ? evento.getArtistasIds().size() : 0, evento.getId(), evento.getArtistasIds());
        return ResponseEntity.ok(dto);
    }

    // GET /admin/events/number - devuelve la cantidad de eventos gestionados
    @GetMapping("/number")
    public ResponseEntity<Long> getNumber() {
        return ResponseEntity.ok(eventoService.getnumber());
    }








    // clase interna para recibir el ID del artista a agregar en un evento
    static class AddArtistRequest {
        private Long artistId;
        public Long getArtistId() { return artistId; }
        public void setArtistId(Long artistId) { this.artistId = artistId; }
    }

}
