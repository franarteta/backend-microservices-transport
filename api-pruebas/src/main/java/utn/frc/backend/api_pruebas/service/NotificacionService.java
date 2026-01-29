package utn.frc.backend.api_pruebas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utn.frc.backend.api_pruebas.mapping.Notificacion;
import utn.frc.backend.api_pruebas.repositories.NotificacionRepository;

@Service
public class NotificacionService {
    // Repositorio de notificaciones
    private final NotificacionRepository notificacionRepository;

    @Autowired
    public NotificacionService(NotificacionRepository repository) {
        this.notificacionRepository = repository;
    }

    public Iterable<Notificacion> getAll(){
        return notificacionRepository.findAll();
    }

    public Notificacion getById(int id) {
        return notificacionRepository.findById(id).orElseThrow();
    }

    public Notificacion create(Notificacion notificacion) {
        return notificacionRepository.save(notificacion);
    }

    public Notificacion update(int id, Notificacion notificacionDetails){
        Notificacion notificacion = getById(id);

        notificacion.setDescripcion(notificacionDetails.getDescripcion());
        notificacion.setFecha(notificacionDetails.getFecha());

        return notificacionRepository.save(notificacion);
    }

    public void delete(int id){
        notificacionRepository.deleteById(id);
    }
}
