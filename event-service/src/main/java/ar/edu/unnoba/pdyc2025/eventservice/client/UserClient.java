package ar.edu.unnoba.pdyc2025.eventservice.client;

import ar.edu.unnoba.pdyc2025.eventservice.dto.ArtistaDTO;
import ar.edu.unnoba.pdyc2025.eventservice.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "user-service", path = "/users")
public interface UserClient {
    @GetMapping("/relacionados/{eventoId}")
    List<UserDTO> getUsuariosRelacionadosConEvento(@PathVariable("eventoId") Long eventoId);
}