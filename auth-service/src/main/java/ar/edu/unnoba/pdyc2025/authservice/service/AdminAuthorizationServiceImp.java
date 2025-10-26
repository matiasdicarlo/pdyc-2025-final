package ar.edu.unnoba.pdyc2025.authservice.service;

import ar.edu.unnoba.pdyc2025.authservice.exception.SinPermisoException;
import ar.edu.unnoba.pdyc2025.authservice.model.Admin;
import ar.edu.unnoba.pdyc2025.authservice.util.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminAuthorizationServiceImp implements AdminAuthorizationService {


    private JwtTokenUtil jwtTokenUtil;


    private AdminService adminService;

    @Autowired
    public AdminAuthorizationServiceImp(JwtTokenUtil jwtTokenUtil, AdminService adminService) {
        this.jwtTokenUtil = jwtTokenUtil;
        this.adminService = adminService;
    }

    @Override
    public Admin authorize(String token) {
        // Verificar si el token es válido
        if (!jwtTokenUtil.verify(token)) {
            throw new SinPermisoException("Token inválido o expirado");
        }
        // Extraer el subject (username)
        String username = jwtTokenUtil.getSubject(token);
        // Buscar el Admin
        Admin admin = adminService.findByUsername(username);
        if (admin == null) {
            throw new SinPermisoException("Admin no encontrado para el token proporcionado");
        }
        return admin;
    }
}
