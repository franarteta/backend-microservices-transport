package utn.frc.backend.api_pruebas.dto;

import lombok.Data;

@Data
public class InteresadoDto {
    private int id;
    private String tipo_documento;
    private String documento;
    private String nombre;
    private String apellido;
    private int restringido;
    private int nro_licencia;
    private String fecha_vencimiento_licencia;
    private String telefono;
}
