package ar.edu.unnoba.pdyc2025.userservice.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"username"}),
        @UniqueConstraint(columnNames = {"email"})
})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String email;

    private String password;

    @ElementCollection
    @CollectionTable(
            name = "user_artist_following",
            joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "artista_id")
    private Set<Long> artistasSeguidosIds = new HashSet<>();

    @ElementCollection
    @CollectionTable(
            name = "user_favorite_events",
            joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "event_id")
    private Set<Long>  eventosFavoritosIds = new HashSet<>();


    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }

    public Set<Long> getArtistasSeguidosIds() {
        return artistasSeguidosIds;
    }

    public void setArtistasSeguidosIds(Set<Long> artistasSeguidosIds) {
        this.artistasSeguidosIds = artistasSeguidosIds;
    }

    public Set<Long> getEventosFavoritosIds() {
        return eventosFavoritosIds;
    }

    public void setEventosFavoritosIds(Set<Long> eventosFavoritosIds) {
        this.eventosFavoritosIds = eventosFavoritosIds;
    }
}