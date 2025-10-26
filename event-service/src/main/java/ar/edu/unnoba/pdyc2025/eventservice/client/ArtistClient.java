package ar.edu.unnoba.pdyc2025.eventservice.client;

import ar.edu.unnoba.pdyc2025.eventservice.dto.ArtistaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "artist-service", path = "/admin/artists")
public interface ArtistClient {
    @GetMapping("/{id}")
    ArtistaDTO getById(@PathVariable("id") Long id);

    @PostMapping("/artists/{id}/events")
    void addEventToArtist(@PathVariable("id") Long artistId, @RequestParam("eventId") Long eventId);

    @DeleteMapping("/artists/{id}/events")
    void removeEventToArtist(@PathVariable("id") Long artistId, @RequestParam("eventId") Long eventId);
}