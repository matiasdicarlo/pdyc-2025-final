package ar.edu.unnoba.pdyc2025.userservice.client;

import ar.edu.unnoba.pdyc2025.userservice.dto.ArtistaDTO;
import ar.edu.unnoba.pdyc2025.userservice.dto.EventoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "event-service", path = "/admin/events")
public interface EventClient {
    @GetMapping("/{id}")
    EventoDTO getById(@PathVariable("id") Long id);
}