package ar.edu.unnoba.pdyc2025.userservice.client;

import ar.edu.unnoba.pdyc2025.userservice.dto.ArtistaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "artist-service", path = "/admin/artists")
public interface ArtistClient {
    @GetMapping("/{id}")
    ArtistaDTO getById(@PathVariable("id") Long id);
}