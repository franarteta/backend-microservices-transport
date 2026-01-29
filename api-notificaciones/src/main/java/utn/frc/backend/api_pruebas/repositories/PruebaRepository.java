package utn.frc.backend.api_pruebas.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import utn.frc.backend.api_pruebas.mapping.Prueba;

import java.util.List;


public interface PruebaRepository extends CrudRepository<Prueba, Long> {
    List<Prueba> findActivoByVehiculo_Id(@Param("idVehiculo") Long idVehiculo);
}
