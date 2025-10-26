package ar.edu.unnoba.pdyc.notificationservice.service;

import ar.edu.unnoba.pdyc.notificationservice.dto.EventoDTO;
import ar.edu.unnoba.pdyc.notificationservice.dto.UsuarioDTO;
import ar.edu.unnoba.pdyc.notificationservice.model.Notificacion;
import ar.edu.unnoba.pdyc.notificationservice.repository.NotificacionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificacionServiceImp implements NotificacionService {

    private final NotificacionRepository notificacionRepository;

    @Autowired
    public NotificacionServiceImp(NotificacionRepository notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }
    public void notificarUsuarios(EventoDTO evento, List<UsuarioDTO> usuarios) {
        for (UsuarioDTO user : usuarios) {
            Notificacion notificacion = new Notificacion();
            notificacion.setUserId(user.getId());
            notificacion.setMensaje("El evento '" + evento.getNombre() + "' cambió su estado a " + evento.getEstado());
            notificacion.setFecha(LocalDateTime.now());
            notificacionRepository.save(notificacion);
        }
    }

    public List<Notificacion> notificacionesUsuario(Long id){
        List<Notificacion> notificaciones= notificacionRepository.findByUserId(id);
        return notificaciones;
    }

    public void marcarLeida(Notificacion notificacion){
        notificacion.setLeida(true);
        notificacionRepository.save(notificacion);
    }



}