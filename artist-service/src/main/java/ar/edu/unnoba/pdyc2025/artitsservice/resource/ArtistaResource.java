package ar.edu.unnoba.pdyc2025.artitsservice.resource;

import ar.edu.unnoba.pdyc2025.artitsservice.client.EventClient;
import ar.edu.unnoba.pdyc2025.artitsservice.client.EventClient;
import ar.edu.unnoba.pdyc2025.artitsservice.dto.ArtistaDTO;
import ar.edu.unnoba.pdyc2025.artitsservice.dto.EventoDTO;
import ar.edu.unnoba.pdyc2025.artitsservice.model.Artista;
import ar.edu.unnoba.pdyc2025.artitsservice.model.EstadoEvento;
import ar.edu.unnoba.pdyc2025.artitsservice.model.Genre;
import ar.edu.unnoba.pdyc2025.artitsservice.service.ArtistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/admin/artists")
public class ArtistaResource {

    private ArtistaService artistaService;

    private final EventClient eventClient;

    @Autowired
    public ArtistaResource(ArtistaService artistaService, EventClient eventClient) {
        this.artistaService = artistaService;
        this.eventClient = eventClient;
    }


    // GET /admin/artists?genre=GENRE - devuelve una lista de artistas, opcionalmente filtrada por género
    @GetMapping
    public ResponseEntity<List<ArtistaDTO>> getAll(@RequestParam(name = "genre", required = false) Genre genre) {
        List<Artista> artistas = artistaService.getAll(genre);
        List<ArtistaDTO> dtoList = new ArrayList<>();
        for (Artista artista : artistas) {
            dtoList.add(new ArtistaDTO(artista.getId(), artista.getNombre(), artista.getGenre(), artista.isActivo(), artista.getEventosIds()));
        }
        return ResponseEntity.ok(dtoList);
    }


    // GET /admin/artists/{id} - devuelve un artista específico según su ID
    @GetMapping("/{id}")
    public ResponseEntity<ArtistaDTO> getById(@PathVariable("id") Long id) {
        Artista a = artistaService.getById(id);
        ArtistaDTO dto = new ArtistaDTO(a.getId(), a.getNombre(), a.getGenre(), a.isActivo(), a.getEventosIds());
        return ResponseEntity.ok(dto);
    }


    // POST /admin/artists - crear un nuevo artista con los datos del cuerpo de la petición
    @PostMapping
    public ResponseEntity<ArtistaDTO> create(@RequestBody Artista artista) {
        Artista creado = artistaService.create(artista);
        ArtistaDTO dto = new ArtistaDTO(creado.getId(), creado.getNombre(), creado.getGenre(), creado.isActivo(),artista.getEventosIds());
        return ResponseEntity.ok(dto);
    }


    // PUT /admin/artists/{id} - actualiza nombre y genero del artista indicado por ID
    @PutMapping("/{id}")
    public ResponseEntity<ArtistaDTO> update(@PathVariable Long id, @RequestBody Artista artista) {
        Artista actualizado = artistaService.update(id, artista);
        ArtistaDTO dto = new ArtistaDTO(actualizado.getId(), actualizado.getNombre(), actualizado.getGenre(), actualizado.isActivo(),artista.getEventosIds());
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}/events")
    public ResponseEntity<List<EventoDTO>> eventosDeArtista(@PathVariable Long id) {
        Artista artista = artistaService.getById(id);
        LocalDate hoy = LocalDate.now();
        List<EventoDTO> vigentes = new ArrayList<>();
        if (artista.getEventosIds() != null) {
            for (Long eventoId : artista.getEventosIds()) {
                EventoDTO evento = eventClient.getById(eventoId);
                if (evento.getFecha().isAfter(hoy)) {
                    evento.setId(eventoId);
                    vigentes.add(evento);
                }
            }
        }
        return ResponseEntity.ok(vigentes);
    }

    @PostMapping("/artists/{id}/events")
    public ResponseEntity<Void> addEvent(@PathVariable Long id, @RequestParam Long eventId) {
        artistaService.addEventToArtist(id, eventId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/artists/{id}/events")
    public ResponseEntity<Void> removeEvent(@PathVariable Long id, @RequestParam Long eventId) {
        artistaService.removeEventToArtist(id, eventId);
        return ResponseEntity.ok().build();
    }

    // DELETE /admin/artists/{id} - borra el artista si nunca participo de eventos, si no lo desactiva
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        artistaService.delete(id);
    }


    // GET /admin/artists/number - devuelve la cantidad de artistas gestionados
    @GetMapping("/number")
    public ResponseEntity<Long> getNumber() {
        return ResponseEntity.ok(artistaService.getnumber());
    }

}
