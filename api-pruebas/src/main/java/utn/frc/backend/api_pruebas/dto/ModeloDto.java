package utn.frc.backend.api_pruebas.dto;

import lombok.Data;

@Data
public class ModeloDto {
    private int id;
    private String descripcion;
    private MarcaDto marca;
}
