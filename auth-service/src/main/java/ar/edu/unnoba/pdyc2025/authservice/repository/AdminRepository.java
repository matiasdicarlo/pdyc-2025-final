package ar.edu.unnoba.pdyc2025.authservice.repository;

import ar.edu.unnoba.pdyc2025.authservice.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Admin findByUsername(String username);
}
