package utn.frc.backend.api_pruebas.repositories;

import org.springframework.data.repository.CrudRepository;
import utn.frc.backend.api_pruebas.mapping.Marca;


public interface MarcaRepository extends CrudRepository<Marca, Long> {
}
