package ar.edu.unnoba.pdyc2025.artitsservice.client;

import ar.edu.unnoba.pdyc2025.artitsservice.dto.EventoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "event-service", path = "/admin/events")
public interface EventClient {
    @GetMapping("/{Id}")
    EventoDTO getById(@PathVariable("Id") Long Id);
}