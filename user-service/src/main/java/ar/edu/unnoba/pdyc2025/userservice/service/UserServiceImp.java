package ar.edu.unnoba.pdyc2025.userservice.service;

import ar.edu.unnoba.pdyc2025.userservice.client.ArtistClient;
import ar.edu.unnoba.pdyc2025.userservice.client.EventClient;
import ar.edu.unnoba.pdyc2025.userservice.client.NotificationClient;
import ar.edu.unnoba.pdyc2025.userservice.dto.*;
import ar.edu.unnoba.pdyc2025.userservice.exception.UsuarioNoEncontradoExeption;
import ar.edu.unnoba.pdyc2025.userservice.model.User;
import ar.edu.unnoba.pdyc2025.userservice.model.enums.EstadoEvento;
import ar.edu.unnoba.pdyc2025.userservice.repository.UserRepository;
import ar.edu.unnoba.pdyc2025.userservice.util.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class UserServiceImp implements UserService {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private final ArtistClient artistClient;
    private EventClient eventClient;

    private NotificationClient notificationClient;
    private UserAuthorizationService userAuthorizationService;

    @Autowired
    public UserServiceImp(UserRepository userRepository, PasswordEncoder passwordEncoder, ArtistClient artistClient, EventClient eventClient, NotificationClient notificationClient, UserAuthorizationService userAuthorizationService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.artistClient = artistClient;
        this.eventClient = eventClient;
        this.notificationClient = notificationClient;
        this.userAuthorizationService = userAuthorizationService;
    }

    @Override
    public User register(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new UsuarioNoEncontradoExeption("Username ya en uso");
        }
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new UsuarioNoEncontradoExeption("Email ya en uso");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public void seguirArtista(Long userId, Long artistaId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UsuarioNoEncontradoExeption("Usuario no encontrado"));
        // Llamo al Artist Client
        ArtistaDTO artista = artistClient.getById(artistaId);
        user.getArtistasSeguidosIds().add(artista.getId());
        userRepository.save(user);
    }

    @Override
    public void dejarDeSeguirArtista(Long userId, Long artistaId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UsuarioNoEncontradoExeption("Usuario no encontrado"));
        // Llamo al Artist Client
        ArtistaDTO artista = artistClient.getById(artistaId);
        user.getArtistasSeguidosIds().remove(artista.getId());
        userRepository.save(user);
    }

    @Override
    public Set<ArtistaDTO> obtenerArtistasSeguidos(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UsuarioNoEncontradoExeption("Usuario no encontrado"));
        Set<ArtistaDTO> artistasSeguidos = new HashSet<>();
        for (Long artistaId : user.getArtistasSeguidosIds()) {
            ArtistaDTO artista = artistClient.getById(artistaId);
            artistasSeguidos.add(artista);
        }
        return artistasSeguidos;
    }


    @Override
    public User findByUsername(String username)  {
        return userRepository.findByUsername(username).orElseThrow(() -> new UsuarioNoEncontradoExeption("Usuario no encontrado"));
    }

    @Override
    public void marcarEventoComoFavorito(Long userId, Long eventId){
        User user = userRepository.findById(userId).orElseThrow(() -> new UsuarioNoEncontradoExeption("Usuario no encontrado"));
        user.getEventosFavoritosIds().add(eventId);
        userRepository.save(user);
    }

    @Override
    public void desmarcarEventoFavorito(Long userId, Long eventId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UsuarioNoEncontradoExeption("Usuario no encontrado"));
        user.getEventosFavoritosIds().remove(eventId);
        userRepository.save(user);
    }

    @Override
    public Set<EventoDTO> obtenerEventosFavoritosVigentes(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UsuarioNoEncontradoExeption("Usuario no encontrado"));
        LocalDate hoy = LocalDate.now();
        Set<EventoDTO> eventosVigentes = new HashSet<>();
        for (Long eventoId : user.getEventosFavoritosIds()) {
            EventoDTO evento = eventClient.getById(eventoId);
            if ((evento.getEstado() == EstadoEvento.CONFIRMED || evento.getEstado() == EstadoEvento.RESCHEDULED) && evento.getFecha().isAfter(hoy)) {
                evento.setId(eventoId);
                eventosVigentes.add(evento);
            }
        }
        return eventosVigentes;
    }

    @Override
    public List<EventoDetalleDTO> obtenerEventosRecomendados(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UsuarioNoEncontradoExeption("Usuario no encontrado"));
        Set<Long> artistasSeguidos = user.getArtistasSeguidosIds();
        LocalDate hoy = LocalDate.now();
        Set<EventoDetalleDTO> recomendados = new HashSet<>();
        List<String> nombresArtistas = new ArrayList<>();
        for (Long artistaId : artistasSeguidos) {
            ArtistaDTO artista = artistClient.getById(artistaId);
            nombresArtistas.add(artista.getNombre());
            if (artista.getEventosIds() != null) {
                for (Long eventoId : artista.getEventosIds()) {
                    EventoDTO evento = eventClient.getById(eventoId);
                    EventoDetalleDTO dto = new EventoDetalleDTO(evento.getNombre(), evento.getFecha(), evento.getEstado(), nombresArtistas);
                    if ((evento.getEstado() == EstadoEvento.CONFIRMED || evento.getEstado() == EstadoEvento.RESCHEDULED) && evento.getFecha().isAfter(hoy)) {
                        recomendados.add(dto);
                    }
                }
            }
        }
        //ordenar por fecha
        List<EventoDetalleDTO> lista = new ArrayList<>(recomendados);
        lista.sort(Comparator.comparing(EventoDetalleDTO::getFecha));
        return lista;
    }

    public List<UsuarioDTO> obtenerUsuarioRelacionados(Long eventoId) {
        List<User> todos = userRepository.findAll();
        List<UsuarioDTO> resultado = new ArrayList<>();
        EventoDTO evento = eventClient.getById(eventoId);
        for (User user : todos) {
            boolean sigueArtista = user.getArtistasSeguidosIds() != null && evento.getArtistasIds() != null && !Collections.disjoint(user.getArtistasSeguidosIds(), evento.getArtistasIds()); //verificar que el evento tenga artistas, que el usuario siga artistas, y ver si tienen en comun
            boolean loTieneEnFavoritos = user.getEventosFavoritosIds() != null && user.getEventosFavoritosIds().contains(eventoId);
            if (sigueArtista || loTieneEnFavoritos) {
                UsuarioDTO usuario= new UsuarioDTO();
                usuario.setId(user.getId());
                usuario.setEmail(user.getEmail());
                resultado.add(usuario);
            }
        }
        return resultado;

    }

    public List<NotificacionDTO> getNotificaciones(String token) {
        User user = userAuthorizationService.authorize(token);
        List<NotificacionDTO> notis= notificationClient.getById(user.getId());
        return notis.stream()
                .map(n -> new NotificacionDTO(n.getMensaje(), n.getFecha(), n.isLeida()))
                .toList();
    }

    public void marcarNotificacionesComoLeidas(String token){
        User user = userAuthorizationService.authorize(token);
        notificationClient.putByUserAndLeidaFalse(user.getId());

    }


}