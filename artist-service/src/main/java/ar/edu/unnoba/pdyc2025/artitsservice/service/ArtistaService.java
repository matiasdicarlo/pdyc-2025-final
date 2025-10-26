package ar.edu.unnoba.pdyc2025.artitsservice.service;

import ar.edu.unnoba.pdyc2025.artitsservice.model.Artista;
import ar.edu.unnoba.pdyc2025.artitsservice.model.Genre;

import java.util.List;

public interface ArtistaService {
    public List<Artista> getAll(Genre genre);
    public Long getnumber();
    public Artista getById(Long id);
    public Artista create(Artista artista);

    public Artista update(Long id, Artista updated);
    public void delete(Long id);
    public List<Artista> getAllActivos();

    void addEventToArtist(Long artistId, Long eventId);
    public void removeEventToArtist(Long artistId, Long eventId);
}
