package ar.edu.unnoba.pdyc2025.authservice.service;

import ar.edu.unnoba.pdyc2025.authservice.model.Admin;
import ar.edu.unnoba.pdyc2025.authservice.util.JwtTokenUtil;
import ar.edu.unnoba.pdyc2025.authservice.util.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

@Service
public class AdminAuthenticationServiceImp implements AdminAuthenticationService {


    private AdminService adminService;


    private PasswordEncoder passwordEncoder;


    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    public AdminAuthenticationServiceImp(AdminService adminService, PasswordEncoder passwordEncoder, JwtTokenUtil jwtTokenUtil) {
        this.adminService = adminService;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenUtil = jwtTokenUtil;
    }

    @Override
    public String authenticate(Admin admin) throws Exception {
        Admin dbAdmin = adminService.findByUsername(admin.getUsername());

        if (!passwordEncoder.verify(admin.getPassword(), dbAdmin.getPassword())) {
            throw new Exception("Invalid password");
        }

        return jwtTokenUtil.generateToken(admin.getUsername());
    }
}
