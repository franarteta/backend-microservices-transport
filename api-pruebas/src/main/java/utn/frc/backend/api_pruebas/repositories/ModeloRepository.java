package utn.frc.backend.api_pruebas.repositories;

import org.springframework.data.repository.CrudRepository;
import utn.frc.backend.api_pruebas.mapping.Modelo;


public interface ModeloRepository extends CrudRepository<Modelo, Long> {
}
