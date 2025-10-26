package ar.edu.unnoba.pdyc2025.artitsservice.exceptionHandler;

import ar.edu.unnoba.pdyc2025.artitsservice.exception.RecursoNoEncontradoExeption;
import ar.edu.unnoba.pdyc2025.artitsservice.exception.RestriccionesExeption;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RecursoNotFoundAdvice {
    @ExceptionHandler(RecursoNoEncontradoExeption.class)
    @ResponseStatus
    public ResponseEntity<String> RecursoNotFoundHandler(RecursoNoEncontradoExeption exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
    }

    @ExceptionHandler (RestriccionesExeption.class)
    @ResponseStatus
    public ResponseEntity<String> RestrictionNotFoundHandler(RestriccionesExeption exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
    }


}
