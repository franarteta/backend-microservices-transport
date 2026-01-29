package utn.frc.backend.api_pruebas.dto;

import lombok.Data;

@Data
public class PosicionDto {
    private int id;
    private String fecha_hora;
    private double latitud;
    private double longitud;
    private int idVehiculo;
}
