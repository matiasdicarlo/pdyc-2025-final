package ar.edu.unnoba.pdyc2025.userservice.service;

import ar.edu.unnoba.pdyc2025.userservice.dto.*;
import ar.edu.unnoba.pdyc2025.userservice.model.User;

import java.util.List;
import java.util.Set;

public interface UserService {
    User register(User user) ;
    User findByUsername(String username) ;
    void seguirArtista(Long userId, Long artistaId);
    void dejarDeSeguirArtista(Long userId, Long artistaId) ;
    Set<ArtistaDTO> obtenerArtistasSeguidos(Long userId) ;
    void marcarEventoComoFavorito(Long userId, Long eventId);
    void desmarcarEventoFavorito(Long userId, Long eventId) ;
    Set<EventoDTO> obtenerEventosFavoritosVigentes(Long userId);
    List<EventoDetalleDTO> obtenerEventosRecomendados(Long userId);
    public List<UsuarioDTO> obtenerUsuarioRelacionados(Long eventoId);
    public List<NotificacionDTO> getNotificaciones(String token);
    public void marcarNotificacionesComoLeidas(String token);
}