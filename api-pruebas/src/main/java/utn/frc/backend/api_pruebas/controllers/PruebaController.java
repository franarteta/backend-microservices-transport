package utn.frc.backend.api_pruebas.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.api_pruebas.dto.PruebaDto;
import utn.frc.backend.api_pruebas.mapping.Interesado;
import utn.frc.backend.api_pruebas.mapping.Prueba;
import utn.frc.backend.api_pruebas.mapping.Vehiculo;
import utn.frc.backend.api_pruebas.service.PruebaService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/prueba")
public class PruebaController {

    @Autowired
    private PruebaService pruebaService;

    @Autowired
    private ModelMapper modelMapper;


    @GetMapping
    public ResponseEntity<Object> response(){
        List<PruebaDto> pruebaDtos = new ArrayList<>();
        pruebaService.getAll().forEach(prueba -> {pruebaDtos.add(modelMapper.map(prueba, PruebaDto.class));});
        return ResponseEntity.ok(pruebaDtos);
    }
    @GetMapping("/id")
    public ResponseEntity<Object> findById(@RequestParam("id") Long id) {
        return ResponseEntity.ok(pruebaService.getById(id));
    }

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    @PostMapping
    public  ResponseEntity<Object> createPosition(@RequestBody PruebaDto pruebaDto){
        Prueba prueba = modelMapper.map(pruebaDto, Prueba.class);

        LocalDate venc;
        Interesado in = pruebaService.getInteresado(prueba.getInteresado().getId());
        Vehiculo veh = pruebaService.getVehiculo(prueba.getVehiculo().getId());
        if (in.getNombre() != null) {
            prueba.setInteresado(in);
        }
        if (veh.getModelo() != null){
            prueba.setVehiculo(veh);
        }

        try {
                venc = LocalDate.parse(prueba.getInteresado().getFecha_vencimiento_licencia(), formatter);
            } catch (DateTimeParseException e) {
                return ResponseEntity.badRequest().body("Formato de fecha inválido. Debe ser 'dd-MM-yyyy'.");
            }
            if (venc.isBefore(LocalDate.now())) {
                return ResponseEntity.badRequest().body("La licencia del interesado esta vencida");
            }
            if (prueba.getInteresado().getRestringido() == 1) {
                return ResponseEntity.badRequest().body("El usuario esta restringido");
            }
            for (Prueba prueba1 : pruebaService.getAll() ){

                if(prueba1.getFecha_hora_fin() == null){
                    if(prueba1.getVehiculo() == prueba.getVehiculo()){
                        return ResponseEntity.badRequest().body("El vehiculo esta siendo usado");
                    };
                }}
            prueba.setFecha_hora_inicio(LocalDate.now().format(formatter));

            pruebaService.create(prueba);
            return ResponseEntity.ok(modelMapper.map(prueba, pruebaDto.getClass()));
    }

    @PutMapping
    public ResponseEntity<Object> finalizarPrueba(@RequestBody PruebaDto pruebaDto){
        Prueba prueba = modelMapper.map(pruebaDto, Prueba.class);
        prueba.setFecha_hora_fin(LocalDate.now().format(formatter));
        pruebaService.update(prueba);
        return ResponseEntity.ok(modelMapper.map(prueba, pruebaDto.getClass()));
    }

    @GetMapping("/del")
    public ResponseEntity<Object> eliminarPrueba(@RequestParam("id") Long id){
        pruebaService.delete(id);
        return ResponseEntity.ok().body("eliminada");

    }

    @GetMapping("/activas")
    public ResponseEntity<Object> listarPruebasActivas(){
        List<PruebaDto> pruebaDtos = new ArrayList<>();
        for (Prueba prueba : pruebaService.getAll()){
            if (prueba.getFecha_hora_fin() == null){
                pruebaDtos.add(modelMapper.map(prueba, PruebaDto.class));
            }
        }
        return ResponseEntity.ok().body(pruebaDtos);
    }
}
