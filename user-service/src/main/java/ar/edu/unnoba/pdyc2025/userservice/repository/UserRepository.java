package ar.edu.unnoba.pdyc2025.userservice.repository;

import ar.edu.unnoba.pdyc2025.userservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}