package ar.edu.unnoba.pdyc2025.artitsservice.service;

import ar.edu.unnoba.pdyc2025.artitsservice.exception.RecursoNoEncontradoExeption;
import ar.edu.unnoba.pdyc2025.artitsservice.exception.RestriccionesExeption;
import ar.edu.unnoba.pdyc2025.artitsservice.model.Artista;
import ar.edu.unnoba.pdyc2025.artitsservice.model.Genre;
import ar.edu.unnoba.pdyc2025.artitsservice.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistaServiceImp implements ArtistaService{
    private final ArtistaRepository artistaRepository;

    @Autowired
    public ArtistaServiceImp(ArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    // obtener todos los artistas, con opción de filtrar por género
    @Override
    public List<Artista> getAll(Genre genre) {
        return genre != null ? artistaRepository.findByGenre(genre) : artistaRepository.findAll();
    }

    // obtener un artista por su ID
    @Override
    public Artista getById(Long id) {
        return artistaRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoExeption("Artista no encontrado"));
    }

    // crear un nuevo artista
    @Override
    public Artista create(Artista artista) {
        return artistaRepository.save(artista);
    }

    // actualizar nombre y género de un artista existente
    @Override
    public Artista update(Long id, Artista updated) {
        Artista artista = getById(id);
        if (!artista.getEventosIds().isEmpty()) {
            throw new RestriccionesExeption("Solo se pueden editar artistas no asociados a eventos");
        } else {
            artista.setNombre(updated.getNombre());
            artista.setGenre(updated.getGenre());
            return artistaRepository.save(artista);
        }
    }

    // eliminar un artista si nunca participó en eventos; de lo contrario, desactivarlo
    @Override
    public void delete(Long id) {
        Artista artista = getById(id);
        if (!artista.getEventosIds().isEmpty()) {
            artista.setActivo(false); // desactivar artista
            artistaRepository.save(artista);
        } else {
            artistaRepository.delete(artista); // eliminar artista completamente
        }
    }

    @Override
    public void addEventToArtist(Long artistId, Long eventId) {
        Artista artista = artistaRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado"));
        artista.getEventosIds().add(eventId);
        artistaRepository.save(artista);
    }

    @Override
    public void removeEventToArtist(Long artistId, Long eventId) {
        Artista artista = artistaRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado"));
        artista.getEventosIds().remove(eventId);
        artistaRepository.save(artista);
    }

    public List<Artista> getAllActivos() {
        return artistaRepository.findByActivoTrue();
    }

    public Long getnumber(){
        Long cantidad= artistaRepository.count();
        return cantidad;
    }

}
