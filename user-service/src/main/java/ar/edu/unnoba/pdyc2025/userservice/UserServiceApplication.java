package ar.edu.unnoba.pdyc2025.userservice;

import ar.edu.unnoba.pdyc2025.userservice.util.JwtTokenUtil;
import ar.edu.unnoba.pdyc2025.userservice.util.PasswordEncoder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;


@EnableDiscoveryClient
@SpringBootApplication
@EnableFeignClients(basePackages = "ar.edu.unnoba.pdyc2025.userservice.client")
public class UserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);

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
