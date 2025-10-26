package ar.edu.unnoba.pdyc2025.authservice.service;

import ar.edu.unnoba.pdyc2025.authservice.model.Admin;

public interface AdminAuthorizationService {
    Admin authorize(String token);
}
