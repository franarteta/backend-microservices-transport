package utn.frc.backend.api_pruebas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utn.frc.backend.api_pruebas.mapping.*;
import utn.frc.backend.api_pruebas.repositories.EmpleadoRepository;
import utn.frc.backend.api_pruebas.repositories.InteresadoRepository;
import utn.frc.backend.api_pruebas.repositories.PruebaRepository;
import utn.frc.backend.api_pruebas.repositories.VehiculoRepository;

import java.util.Optional;

@Service
public class PruebaService {
    private final PruebaRepository repository;
    private VehiculoRepository vehiculoRepository;
    private InteresadoRepository interesadoRepository;
    private EmpleadoRepository empleadoRepository;

    @Autowired
    public PruebaService(PruebaRepository repository, VehiculoRepository vehiculoRepository, EmpleadoRepository empleadoRepository, InteresadoRepository interesadoRepository){
        this.repository = repository;
        this.vehiculoRepository = vehiculoRepository;
        this. interesadoRepository = interesadoRepository;
        this.empleadoRepository = empleadoRepository;
    }

    public Prueba getById(Long id){
        return repository.findById(id).orElseThrow();
    }


    public Iterable<Prueba> getAll(){
        return repository.findAll();
    }

    public Prueba save(Prueba p){
        return repository.save(p);
    }
    public Interesado getInteresado(Long id){
        if (interesadoRepository.existsById(id)){
            return interesadoRepository.findById(id).orElseThrow();
        }else{
            return new Interesado();
        }
    }

    public void create(Prueba prueba) {
        Vehiculo vehiculo = vehiculoRepository.findById(prueba.getVehiculo().getId()).orElseGet(() -> vehiculoRepository.save(prueba.getVehiculo()));
        prueba.setVehiculo(vehiculo);
        System.out.println(prueba.getInteresado().toString());
        Interesado interesado = interesadoRepository.findById(prueba.getInteresado().getId()).orElseGet(() -> interesadoRepository.save(prueba.getInteresado()));
        prueba.setInteresado(interesado);
        Empleado empleado = empleadoRepository.findById(prueba.getEmpleado().getLegajo()).orElseGet(() -> empleadoRepository.save(prueba.getEmpleado()));
        prueba.setEmpleado(empleado);
        System.out.println(prueba);
        repository.save(prueba);
    }


    public Vehiculo getVehiculo(Long id) {
        if (vehiculoRepository.existsById(id)){
            return vehiculoRepository.findById(id).orElseThrow();
        }else{
            return new Vehiculo();
        }

    }

    public void update(Prueba prueba){
        Prueba p1 = getById(prueba.getId());
        p1.setFecha_hora_fin(prueba.getFecha_hora_fin());
        p1.setComentarios(prueba.getComentarios());
        repository.save(p1);
    }

    public void delete(Long id){
        Prueba prueba = getById(id);
        repository.delete(prueba);
    }

    public Optional<Prueba> findById(long idPrueba) {
        return repository.findById(idPrueba);
    }
}
