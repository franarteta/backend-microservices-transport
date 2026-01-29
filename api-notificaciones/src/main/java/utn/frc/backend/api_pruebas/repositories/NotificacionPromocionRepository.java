package utn.frc.backend.api_pruebas.repositories;

import org.springframework.data.repository.CrudRepository;
import utn.frc.backend.api_pruebas.mapping.Modelo;
import utn.frc.backend.api_pruebas.mapping.NotificacionPromocion;

public interface NotificacionPromocionRepository extends CrudRepository<NotificacionPromocion, Long> {
}
