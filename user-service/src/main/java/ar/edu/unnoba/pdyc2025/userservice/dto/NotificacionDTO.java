package ar.edu.unnoba.pdyc2025.userservice.dto;

import java.time.LocalDateTime;

public class NotificacionDTO {
    private String mensaje;
    private LocalDateTime fecha;
    private boolean leida;

    public NotificacionDTO(String mensaje, LocalDateTime fecha, boolean leida) {
        this.mensaje = mensaje;
        this.fecha = fecha;
        this.leida = leida;
    }


    public String getMensaje() { return mensaje; }
    public LocalDateTime getFecha() { return fecha; }
    public boolean isLeida() { return leida; }
}
