package ar.edu.unnoba.pdyc2025.userservice.client;
import ar.edu.unnoba.pdyc2025.userservice.dto.NotificacionDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@FeignClient(name = "notification-service", path = "/notificaciones/users")
public interface NotificationClient {

    @GetMapping("/{id}")
    List<NotificacionDTO> getById(@PathVariable("id") Long id);

    @PutMapping("/{id}")
    void putByUserAndLeidaFalse(@PathVariable("id") Long id);
}