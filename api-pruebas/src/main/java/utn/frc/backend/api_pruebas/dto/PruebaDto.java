package utn.frc.backend.api_pruebas.dto;

import lombok.Data;

@Data
public class PruebaDto {
    private int id;
    private String fecha_hora_inicio;
    private String fecha_hora_fin;
    private String comentarios;
    private EmpleadoDto empleado;
    private InteresadoDto interesado;
    private VehiculoDto vehiculo;
}
