package utn.frc.backend.api_pruebas.repositories;

import org.springframework.data.repository.CrudRepository;
import utn.frc.backend.api_pruebas.mapping.Interesado;

import java.util.Optional;


public interface InteresadoRepository extends CrudRepository<Interesado, Long> {
    Interesado findByTelefono(String telefono);
}
