package utn.frc.backend.api_pruebas.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.api_pruebas.dto.PosicionDto;
import utn.frc.backend.api_pruebas.mapping.Posicion;
import utn.frc.backend.api_pruebas.service.PosicionService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/posicion")
public class PosicionController {


    @Autowired
    private PosicionService repository;

    @Autowired
    private ModelMapper modelMapper;


    @GetMapping
    public ResponseEntity<Object> reponse() {
        List<PosicionDto> posicionDtos = new ArrayList<>();
        repository.getAll().forEach(repository -> posicionDtos.add(modelMapper.map(repository, PosicionDto.class)));
        return ResponseEntity.ok(posicionDtos);
    }

    @GetMapping("/id")
    public ResponseEntity<Object> findById(@RequestParam("id") Long id) {
        return ResponseEntity.ok(repository.getById(id));
    }

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    @PostMapping
    public ResponseEntity<PosicionDto> createPosition(@RequestBody PosicionDto posicionDto) {
        Posicion posicion = modelMapper.map(posicionDto, Posicion.class);
        // System.out.println(posicion.toString());
        posicion.setFecha_hora(LocalDate.now().format(formatter));
        System.out.println(posicion);
        Posicion savedPosicion = repository.create(posicion);
        

        return ResponseEntity.ok(modelMapper.map(posicion, posicionDto.getClass()));
    }


}
