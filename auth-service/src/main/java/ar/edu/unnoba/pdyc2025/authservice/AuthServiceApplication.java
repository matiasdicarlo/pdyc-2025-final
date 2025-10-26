package ar.edu.unnoba.pdyc2025.authservice;

import ar.edu.unnoba.pdyc2025.authservice.util.JwtTokenUtil;
import ar.edu.unnoba.pdyc2025.authservice.util.PasswordEncoder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@EnableDiscoveryClient
@SpringBootApplication
public class AuthServiceApplication {


    public static void main(String[] args) {
        SpringApplication.run(AuthServiceApplication.class, args);
        //Para generar la primera contraseña para Admin
        //String contraseña= new GenerarContraseña().generarContraseña();
        //System.out.printf(contraseña);
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new PasswordEncoder();
    }
    @Bean
    public JwtTokenUtil jwtTokenUtil(){
        return new JwtTokenUtil();
    }

}
