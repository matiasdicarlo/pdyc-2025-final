package ar.edu.unnoba.pdyc.notificationservice.client;

import ar.edu.unnoba.pdyc.notificationservice.dto.UsuarioDTO;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "user-service")
public interface UserClient {
    @GetMapping("/users/relacionados")
    List<UsuarioDTO> obtenerUsuariosRelacionados(@RequestParam("eventoId") Long eventoId);
}