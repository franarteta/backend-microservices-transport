package utn.frc.backend.api_pruebas.dto;

import lombok.Data;

@Data
public class VehiculoDto {
    private int id;
    private ModeloDto modelo;
    private String patente;
}
