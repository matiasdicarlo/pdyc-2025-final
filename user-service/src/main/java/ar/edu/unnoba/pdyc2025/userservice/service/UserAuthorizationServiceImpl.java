package ar.edu.unnoba.pdyc2025.userservice.service;


import ar.edu.unnoba.pdyc2025.userservice.exception.SinPermisoEception;
import ar.edu.unnoba.pdyc2025.userservice.model.User;
import ar.edu.unnoba.pdyc2025.userservice.util.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class UserAuthorizationServiceImpl implements UserAuthorizationService {
    private JwtTokenUtil jwtTokenUtil;
    private UserService userService;

    @Autowired
    public UserAuthorizationServiceImpl(JwtTokenUtil jwtTokenUtil, @Lazy UserService userService) {
        this.jwtTokenUtil = jwtTokenUtil;
        this.userService = userService;
    }

    @Override
    public User authorize(String token) {
        if (!jwtTokenUtil.verify(token)) {
            throw new SinPermisoEception("Token inválido");
        }

        String username = jwtTokenUtil.getSubject(token);
        return userService.findByUsername(username);
    }
}