package utn.frc.backend.api_pruebas.repositories;

import org.springframework.data.repository.CrudRepository;
import utn.frc.backend.api_pruebas.mapping.Vehiculo;


public interface VehiculoRepository extends CrudRepository<Vehiculo, Long> {
}
