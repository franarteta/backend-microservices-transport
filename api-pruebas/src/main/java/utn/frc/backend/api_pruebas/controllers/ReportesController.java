package utn.frc.backend.api_pruebas.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.api_pruebas.dto.PruebaDto;
import utn.frc.backend.api_pruebas.mapping.Posicion;
import utn.frc.backend.api_pruebas.mapping.Prueba;
import utn.frc.backend.api_pruebas.service.NotificacionService;
import utn.frc.backend.api_pruebas.service.PosicionService;
import utn.frc.backend.api_pruebas.service.PruebaService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@RestController
@RequestMapping("/api/reportes")
public class ReportesController {

    @Autowired
    private PruebaService pruebaService;

    @Autowired
    private PosicionService posicionesService;

    @Autowired
    private NotificacionService notificacionesServices;

    @Autowired
    private ModelMapper mapper;


    public double calcularDistancia(double lat1, double lon1, double lat2, double lon2) {
        // Distancia euclídea en un plano
        return Math.sqrt(Math.pow(lat2 - lat1, 2) + Math.pow(lon2 - lon1, 2));
    }


    // Reporte 1
    @GetMapping("/incidentes")
    public ResponseEntity<Object> reportesIncidentes() {
        List<PruebaDto> pruebaDtoLista = new ArrayList<>();

        notificacionesServices.getAll().forEach(noti -> {
            if (noti.getPrueba() != null) {
                pruebaDtoLista.add(mapper.map(noti.getPrueba(), PruebaDto.class));
            }
        });

        if (pruebaDtoLista.isEmpty()) {
            return ResponseEntity.badRequest().body("No se encontraron pruebas que estén fuera de los límites");
        }

        return ResponseEntity.ok(pruebaDtoLista);
    }

    // Reporte 2
    @GetMapping("/empleado/{legajo}")
    public ResponseEntity<Object> reportesEmpleado(@PathVariable("legajo") int legajo){
        List<PruebaDto> pruebaDtoList = new ArrayList<>();
        // Empiezo recorriendo las notificaciones
        notificacionesServices.getAll().forEach(noti->{
            // Si la notificacion tiene una prueba y el empleado coincide con el legajo, se añade
            if(noti.getPrueba() != null && noti.getPrueba().getEmpleado().getLegajo() == legajo )
                pruebaDtoList.add(mapper.map(noti.getPrueba(),PruebaDto.class));
        });

        if(pruebaDtoList.isEmpty())
            return ResponseEntity.badRequest().body("no se encontraron pruebas con incidentes para este empleado");

        return ResponseEntity.ok(pruebaDtoList);
    }

    // Reporte 3
    @GetMapping("/kilometros/{id_prueba}")
    public ResponseEntity<Object> reportesKilometros(@PathVariable("id_prueba") int id_prueba,
                                                     @RequestParam(value = "fecha_inicio") String fecha_inicio,
                                                     @RequestParam(value = "fecha_fin")  String fecha_fin) {
        AtomicReference<Double> distancia = new AtomicReference<>(0.0);
        final Posicion[] ultima = {null};

        Optional<Prueba> optionalPrueba = pruebaService.findById((long) id_prueba);
        if (optionalPrueba.isEmpty()) {
            return ResponseEntity.badRequest().body("La prueba no existe");
        }
        Prueba prueba = optionalPrueba.get();

        // Si la prueba no tiene posiciones, se retorna un bad request
        if (prueba.getVehiculo().getPosiciones().isEmpty()) {
            return ResponseEntity.badRequest().body("La prueba no contiene posiciones");
        }

        // Se recorren las posiciones de la prueba
        LocalDate fechaInicio = LocalDate.parse(fecha_inicio, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        LocalDate fechaFin = LocalDate.parse(fecha_fin, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        prueba.getVehiculo().getPosiciones().stream().filter(pos ->
                // Se valida que la posición esté dentro del periodo
                pos.validarPeriodo(fechaInicio, fechaFin)
        ).forEach(pos -> {
            // Se calcula la distancia entre la posición actual y la anterior utilizando la distancia euclídea
            if (ultima[0] == null)
                ultima[0] = pos;
            distancia.updateAndGet(v -> (v + calcularDistancia(ultima[0].getLatitud(), ultima[0].getLongitud(),
                    pos.getLatitud(), pos.getLongitud())));
            ultima[0] = pos;
        });

        // Se retorna la distancia recorrida
        return ResponseEntity.ok("La distancia recorrida en la prueba es: " + distancia.get() + " km");
    }

    // Reporte 4
    @GetMapping("/pruebas/{id}")
    public ResponseEntity<Object> reportesPruebas(@PathVariable("id") int id){
        List<PruebaDto> pruebaList = new ArrayList<>();
        Iterable<Prueba> iterableP = pruebaService.getAll();

        // Voy recorriendo las pruebas
        iterableP.forEach(prueba -> {
            if(prueba.getVehiculo().getId() == id){
                pruebaList.add(mapper.map(prueba, PruebaDto.class));
            }
        });

        if(pruebaList.isEmpty())
            return ResponseEntity.badRequest().body("no se encontraron pruebas para ese vehiculo");

        return ResponseEntity.ok(pruebaList);
    }
}

