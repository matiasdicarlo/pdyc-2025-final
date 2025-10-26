package ar.edu.unnoba.pdyc.notificationservice.resource;


import ar.edu.unnoba.pdyc.notificationservice.client.EventClient;
import ar.edu.unnoba.pdyc.notificationservice.client.UserClient;
import ar.edu.unnoba.pdyc.notificationservice.dto.EventoDTO;
import ar.edu.unnoba.pdyc.notificationservice.dto.NotificacionDTO;
import ar.edu.unnoba.pdyc.notificationservice.dto.UsuarioDTO;
import ar.edu.unnoba.pdyc.notificationservice.model.Notificacion;
import ar.edu.unnoba.pdyc.notificationservice.service.NotificacionServiceImp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/notificaciones")
public class NotificacionResource {


    private final NotificacionServiceImp notificacionService;

    private final UserClient userClient;


    public NotificacionResource(NotificacionServiceImp service, UserClient userClient) {
        this.notificacionService = service;
        this.userClient = userClient;
    }

    // POST /notificaciones/evento - eviar notificaciones a usuarios de cambio en el evento
    @PostMapping("/evento")
    public ResponseEntity<Void> recibirEvento(@RequestBody EventoDTO dto) {
        System.out.println("Evento recibido: " + dto);
        List<UsuarioDTO> usuarios =  userClient.obtenerUsuariosRelacionados(dto.getId());
        notificacionService.notificarUsuarios(dto, usuarios);
        return ResponseEntity.ok().build();
    }

    // GET /notificaciones/users/id - consultar notificaciones del usuario
    @GetMapping ("/users/{id}")
    public ResponseEntity<List<NotificacionDTO>> notificacionesUsuario(@PathVariable Long id) {
        List<Notificacion> notificaciones= notificacionService.notificacionesUsuario(id);
        List<NotificacionDTO> notificacionDTOS= new ArrayList<>();
        for(Notificacion notificacion: notificaciones){
            NotificacionDTO notificacionDTO = new NotificacionDTO(notificacion.getMensaje(), notificacion.getFecha(), notificacion.isLeida());
            notificacionDTOS.add(notificacionDTO);
        }
        return ResponseEntity.ok(notificacionDTOS);
    }

    @PutMapping ("/users/{id}")
    public ResponseEntity<Void> marcarLeidas(@PathVariable Long id) {
        List<Notificacion> notificaciones= notificacionService.notificacionesUsuario(id);
        List<NotificacionDTO> notificacionDTOS= new ArrayList<>();
        for(Notificacion notificacion: notificaciones){
            notificacionService.marcarLeida(notificacion);
        }
        return ResponseEntity.ok().build();
    }


}