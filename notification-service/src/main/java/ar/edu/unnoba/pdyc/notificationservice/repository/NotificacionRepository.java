package ar.edu.unnoba.pdyc.notificationservice.repository;

import ar.edu.unnoba.pdyc.notificationservice.model.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {
    List<Notificacion> findByUserId(Long userId);
    List<Notificacion> findByUserIdAndLeidaFalse(Long userId);
    List<Notificacion> findByUserIdAndLeidaFalseOrderByFechaDesc(Long userId);
}