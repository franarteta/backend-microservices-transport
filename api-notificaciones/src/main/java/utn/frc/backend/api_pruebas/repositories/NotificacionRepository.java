package utn.frc.backend.api_pruebas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.frc.backend.api_pruebas.mapping.Notificacion;

public interface NotificacionRepository extends JpaRepository<Notificacion, Integer> {
}