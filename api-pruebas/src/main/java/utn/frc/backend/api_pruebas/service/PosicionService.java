package utn.frc.backend.api_pruebas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utn.frc.backend.api_pruebas.mapping.*;
import utn.frc.backend.api_pruebas.repositories.PosicionRepository;
import utn.frc.backend.api_pruebas.repositories.VehiculoRepository;

@Service
public class PosicionService {
    private final PosicionRepository repository;

    private final VehiculoRepository vehiculoRepository;

    @Autowired
    public PosicionService(PosicionRepository repository, VehiculoRepository vehiculoRepository) {
        this.repository = repository;
        this.vehiculoRepository = vehiculoRepository;

    }


    public Iterable<Posicion> getAll(){
        return repository.findAll();
    }

    public Posicion getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Posicion save(Posicion p){
        return repository.save(p);
    }

    public Posicion create(Posicion posicion) {

        // Buscar el vehículo por ID
        Long vehiculoId = posicion.getVehiculo().getId();
        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));

        // Asignar el vehículo a la posición
        posicion.setVehiculo(vehiculo);

        // Guardar la posición
        return repository.save(posicion);
    }




    public Posicion update(Long id, Posicion posicionDetails){
        Posicion posicion = getById(id);

        posicion.setFecha_hora(posicionDetails.getFecha_hora());
        posicion.setLatitud(posicionDetails.getLatitud());
        posicion.setLongitud(posicionDetails.getLongitud());
        posicion.setVehiculo(posicionDetails.getVehiculo());

        return repository.save(posicion);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }



}
