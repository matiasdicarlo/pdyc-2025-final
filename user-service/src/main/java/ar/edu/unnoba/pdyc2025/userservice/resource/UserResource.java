package ar.edu.unnoba.pdyc2025.userservice.resource;

import ar.edu.unnoba.pdyc2025.userservice.client.EventClient;
import ar.edu.unnoba.pdyc2025.userservice.dto.*;
import ar.edu.unnoba.pdyc2025.userservice.exception.SinPermisoEception;
import ar.edu.unnoba.pdyc2025.userservice.model.User;
import ar.edu.unnoba.pdyc2025.userservice.repository.UserRepository;
import ar.edu.unnoba.pdyc2025.userservice.service.UserAuthorizationService;
import ar.edu.unnoba.pdyc2025.userservice.service.UserService;
import ar.edu.unnoba.pdyc2025.userservice.util.JwtTokenUtil;
import ar.edu.unnoba.pdyc2025.userservice.util.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/users")
public class UserResource {
    private UserService userService;
    private JwtTokenUtil jwtTokenUtil;
    private PasswordEncoder passwordEncoder;
    private UserAuthorizationService userAuthorizationService;

    private EventClient eventClient;

    private UserRepository userRepository;

    @Autowired
    public UserResource(UserService userService, JwtTokenUtil jwtTokenUtil, PasswordEncoder passwordEncoder, UserAuthorizationService userAuthorizationService, EventClient eventClient, UserRepository userRepository) {
        this.userService = userService;
        this.jwtTokenUtil = jwtTokenUtil;
        this.passwordEncoder = passwordEncoder;
        this.userAuthorizationService= userAuthorizationService;
        this.eventClient = eventClient;
        this.userRepository = userRepository;
    }

    // POST /users/register - Registrar un nuevo usuario.
    @PostMapping("/register")
    public String register(@RequestBody UserRegistrationDTO dto)  {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        userService.register(user);
        return "Usuario registrado correctamente";
    }

    // POST /users/login - Autenticar a un usuario y retornar un JWT
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginDTO dto) {
        User user = userService.findByUsername(dto.getUsername());
        String token = jwtTokenUtil.generateToken(user.getUsername());
        Map<String, String> responseBody = new HashMap<>();
        responseBody.put("token", token);
        if (!passwordEncoder.verify(dto.getPassword(), user.getPassword())) {
            throw new SinPermisoEception("Credenciales inválidas");
        }
        return ResponseEntity.ok(responseBody);
    }

    //GET /users/id - Devuelve el id del user en base al token
    @GetMapping("/id")
    public ResponseEntity<Long> getId(@RequestHeader("Authorization") String token) {
        User user = userAuthorizationService.authorize(token);
        return ResponseEntity.ok(user.getId());
    }

    // POST /users/{userId}/follow/{artistId} - El usuario sigue al artista indicado
    @PostMapping("/{userId}/follow/{artistId}")
    public ResponseEntity<String> seguirArtista(@PathVariable Long userId, @PathVariable Long artistId) {
        userService.seguirArtista(userId, artistId);
        return ResponseEntity.ok("Artista seguido correctamente");
    }
    // DELETE /users/{userId}/unfollow/{artistId} -El usuario deja de seguir al artista indicado
    @DeleteMapping("/{userId}/unfollow/{artistId}")
    public ResponseEntity<String> dejarDeSeguirArtista(@PathVariable Long userId, @PathVariable Long artistId) {
        userService.dejarDeSeguirArtista(userId, artistId);
        return ResponseEntity.ok("Artista dejado de seguir");
    }

    // GET /users/{userId}/following - Devuelve todos los artistas que sigue el usuario
    @GetMapping("/{userId}/following")
    public ResponseEntity<Set<ArtistaDTO>> artistasSeguidos(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.obtenerArtistasSeguidos(userId));
    }
    // POST /users/{userId}/favorite/{eventId} - Marcar un evento como favorito
    @PostMapping("/{userId}/favorite/{eventId}")
    public ResponseEntity<String> marcarFavorito(@PathVariable Long userId, @PathVariable Long eventId) {
        userService.marcarEventoComoFavorito(userId, eventId);
        return ResponseEntity.ok("Evento marcado como favorito");
    }
    // DELETE /users/{userId}/favorite/{eventId} - Quitar un evento de favoritos
    @DeleteMapping("/{userId}/favorite/{eventId}")
    public ResponseEntity<String> desmarcarFavorito(@PathVariable Long userId, @PathVariable Long eventId) {
        userService.desmarcarEventoFavorito(userId, eventId);
        return ResponseEntity.ok("Evento eliminado de favoritos");
    }

    // GET /users/{userId}/favorites - Devuelve eventos favoritos vigentes del usuario
    @GetMapping("/{userId}/favorites")
    public ResponseEntity<Set<EventoDTO>> eventosFavoritos(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.obtenerEventosFavoritosVigentes(userId));
    }

    // GET /users/{id}/recommended - Mostrar eventos próximos donde actuen artistas que el usuario sigue
    @GetMapping("/{userId}/recommended")
    public ResponseEntity<List<EventoDetalleDTO>> eventosRecomendados(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.obtenerEventosRecomendados(userId));
    }

    // GET /users/relacionados - devolver los usuarios seguidores de artistas o con eventos favoritos
    @GetMapping("/relacionados")
    public List<UsuarioDTO> obtenerUsuariosRelacionados(@RequestParam Long eventoId){
        return userService.obtenerUsuarioRelacionados(eventoId);

    }

    //GET /users/notificaciones - Devuelve las notificaciones del user
    @GetMapping("/notificaciones")
    public ResponseEntity<List<NotificacionDTO>> getNotificaciones(@RequestHeader("Authorization") String token) {
        try {
            return ResponseEntity.ok(userService.getNotificaciones(token));
        } catch (Exception e) {
            return ResponseEntity.status(403).build();
        }
    }

   //PUT /users/notificaciones/leidas - Marca las notificaciones del user no leidas como leidas
    @PutMapping("/notificaciones/leidas")
    public ResponseEntity<Void> marcarComoLeidas(@RequestHeader("Authorization") String token) {
        try {
            userService.marcarNotificacionesComoLeidas(token);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(403).build();
        }
    }



}