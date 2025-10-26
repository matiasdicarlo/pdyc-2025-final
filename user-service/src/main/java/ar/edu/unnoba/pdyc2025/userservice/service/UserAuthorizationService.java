package ar.edu.unnoba.pdyc2025.userservice.service;

import ar.edu.unnoba.pdyc2025.userservice.model.User;

public interface UserAuthorizationService {
    User authorize(String token) ;
}