package utn.frc.backend.api_pruebas.repositories;

import org.springframework.data.repository.CrudRepository;
import utn.frc.backend.api_pruebas.mapping.Posicion;

import java.util.Optional;


public interface PosicionRepository extends CrudRepository<Posicion, Long> {
    Optional<Posicion> findById(Long id);
}
