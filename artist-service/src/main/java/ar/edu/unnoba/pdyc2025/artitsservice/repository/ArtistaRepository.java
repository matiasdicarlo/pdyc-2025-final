package ar.edu.unnoba.pdyc2025.artitsservice.repository;

import ar.edu.unnoba.pdyc2025.artitsservice.model.Artista;
import ar.edu.unnoba.pdyc2025.artitsservice.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {
    List<Artista> findByGenre(Genre genre);

    List<Artista> findByActivoTrue();
}
