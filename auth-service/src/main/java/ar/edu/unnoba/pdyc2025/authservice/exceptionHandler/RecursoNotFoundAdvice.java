package ar.edu.unnoba.pdyc2025.authservice.exceptionHandler;

import ar.edu.unnoba.pdyc2025.authservice.exception.SinPermisoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RecursoNotFoundAdvice {


    @ExceptionHandler (SinPermisoException.class)
    @ResponseStatus
    public ResponseEntity<String> SinPermisoFoundHandler(SinPermisoException exception){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(exception.getMessage());
    }


}
