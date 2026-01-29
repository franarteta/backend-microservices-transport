package utn.frc.backend.api_pruebas.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.api_pruebas.dto.ConfiguracionDto;
import utn.frc.backend.api_pruebas.dto.NotificacionDto;
import utn.frc.backend.api_pruebas.dto.PosicionDto;
import utn.frc.backend.api_pruebas.mapping.*;
import utn.frc.backend.api_pruebas.repositories.*;
import utn.frc.backend.api_pruebas.service.GeolocalizacionService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/api/notificacion")
public class VehiculoController {

    @Autowired
    private PosicionRepository posicionRepository;

    @Autowired
    private PruebaRepository pruebaRepository;

    @Autowired
    private NotificacionPromocionRepository notificacionPromocionRepository;

    @Autowired
    private InteresadoRepository interesadoRepository;

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Autowired
    private NotificacionRepository notificacionRepository;

    @Autowired
    private GeolocalizacionService geolocalizacionService;

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");


    private Vehiculo obtenerVehiculo(Long idVehiculo) {
        return vehiculoRepository.findById(idVehiculo).orElseThrow();
    }

    @PostMapping("/vehiculo/{idVehiculo}/posicion")
    public ResponseEntity<Object> recibirPosicion(@PathVariable Long idVehiculo,
                                                   @RequestBody PosicionDto posicionDTO) {

        // Guardar la posición
        Posicion posicion = new Posicion();
         // Asegurando que posicion tenga un vehículo asociado
        try {
            Vehiculo vehiculo = obtenerVehiculo(idVehiculo);
            posicion.setVehiculo(vehiculo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("No se encontro el vehiculo: " + idVehiculo);
        }
        posicion.setLatitud( posicionDTO.getLatitud());
        posicion.setLongitud( posicionDTO.getLongitud());
        posicion.setFechaHora(LocalDate.now().format(formatter));
        posicionRepository.save(posicion);

        // Validar si el vehículo está en una prueba
        List<Prueba> pruebas = pruebaRepository.findActivoByVehiculo_Id(idVehiculo);
        for (Prueba prueba : pruebas) {
            if (prueba != null) {

                // Obtener configuración de la agencia
                ConfiguracionDto config = geolocalizacionService.getConfiguracion();

                // Verificar si el vehículo está fuera de los límites permitidos
                boolean fueraDeLimites = geolocalizacionService.verificarFueraDeLimites(
                        posicion.getLatitud(), posicion.getLongitud(), config);

                if (fueraDeLimites) {
                    // Crear notificación
                    Notificacion notificacion = new Notificacion();
                    notificacion.setPosicion(posicion);
                    notificacion.setPrueba(prueba);
                    notificacion.setDescripcion("El vehículo ha excedido los límites permitidos.");
                    notificacion.setFecha(LocalDate.now().format(formatter));
                    notificacionRepository.save(notificacion);


                    // Marcar interesado como restringido
                    Interesado interesado = prueba.getInteresado();
                    interesado.setRestringido(1);
                    interesadoRepository.save(interesado);
                    return ResponseEntity.ok().body("Notificacion enviada, interesado restringido");
                }
            }
        }

        return ResponseEntity.ok().body("Vehiculo dentro de los limites permitidos");

    }

    @PostMapping("/promocion")
    public ResponseEntity<String> enviarPromocion(@RequestBody NotificacionDto notificacionDto) {
        List<String> telefonos = notificacionDto.getTelefonoInteresados() != null ? Arrays.asList(notificacionDto.getTelefonoInteresados()) : Collections.emptyList();
        System.out.println(telefonos);

        List<Interesado> interesadosToNotify = new ArrayList<>(); // Recoger interesados por separado

        for (String telefono : telefonos) {
            Interesado interesado = interesadoRepository.findByTelefono(telefono);
            if (interesado != null) {
                interesadosToNotify.add(interesado); // Recoger interesados por separado
            }
        }

        if (!interesadosToNotify.isEmpty()) {
            for (Interesado interesado : interesadosToNotify) {
                NotificacionPromocion notificacionPromocion = new NotificacionPromocion(); // Crear una nueva instancia para cada interesado
                notificacionPromocion.setDescripcion(notificacionDto.getDescripcion());
                notificacionPromocion.setFecha(LocalDate.now().format(formatter));
                notificacionPromocion.setInteresadoId(interesado.getId());
                notificacionPromocion.getInteresados().add(interesado); // Añadir interesado ahora
                System.out.println(notificacionPromocion);
                notificacionPromocionRepository.save(notificacionPromocion);
            }
        }

        if (interesadosToNotify.isEmpty()) {
            return ResponseEntity.ok("No se encontraron teléfonos asociados a los interesados");
        } else {
            return ResponseEntity.ok("Promociones enviadas correctamente");
        }
    }

}