package ar.edu.unnoba.pdyc2025.artitsservice.resource;

import ar.edu.unnoba.pdyc2025.artitsservice.client.EventClient;
import ar.edu.unnoba.pdyc2025.artitsservice.dto.EventoDTO;
import ar.edu.unnoba.pdyc2025.artitsservice.model.Artista;
import ar.edu.unnoba.pdyc2025.artitsservice.model.EstadoEvento;
import ar.edu.unnoba.pdyc2025.artitsservice.service.ArtistaService;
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
@RequestMapping("/artists")
public class ArtistaPublicResource {
    private ArtistaService artistaService;
    private final EventClient eventClient;

    @Autowired
    public ArtistaPublicResource(ArtistaService artistaService, EventClient eventClient) {
        this.artistaService = artistaService;
        this.eventClient = eventClient;
    }


    //Endpoints Públicos
    //GET /artists/active - Devuelve todos los artistas activos
    @GetMapping("/active")
    public List<Artista> getArtistasActivos() {
        return artistaService.getAllActivos();
    }

    //GET /artists/{id}/events - Devuelve eventos vigentes del artista CONFIRMED o RESCHEDULED, fecha > hoy
    @GetMapping("/{id}/events")
    public ResponseEntity<List<EventoDTO>> eventosDeArtista(@PathVariable Long id) {
        Artista artista = artistaService.getById(id);
        LocalDate hoy = LocalDate.now();
        List<EventoDTO> vigentes = new ArrayList<>();
        if (artista.getEventosIds() != null) {
            for (Long eventoId : artista.getEventosIds()) {
                EventoDTO evento = eventClient.getById(eventoId);
                if ((evento.getEstado() == EstadoEvento.CONFIRMED || evento.getEstado() == EstadoEvento.RESCHEDULED) && evento.getFecha().isAfter(hoy)) {
                    vigentes.add(evento);
                }
            }
        }
        return ResponseEntity.ok(vigentes);
    }
}