package utn.frc.backend.api_pruebas.mapping;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Entity
@Data
@Table(name = "posiciones")
public class Posicion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fecha_hora;
    private int latitud;
    private int longitud;

    @ManyToOne
    @JoinColumn(name = "id_vehiculo")
    private Vehiculo vehiculo;


    public boolean validarPeriodo(LocalDate fecha_inicio, LocalDate fecha_fin) {
        try {
            // Definir un DateTimeFormatter para el formato esperado
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            // Convertir fecha_hora (String) a LocalDate usando el formato adecuado
            LocalDate fecha = LocalDate.parse(fecha_hora, formatter);

            // Comparar las fechas
            return (fecha.equals(fecha_inicio) || fecha.equals(fecha_fin) ||
                    (fecha.isAfter(fecha_inicio) && fecha.isBefore(fecha_fin)));
        } catch (DateTimeParseException e) {
            // Manejar el error si la fecha no es válida
            System.err.println("Error al parsear fecha_hora: " + e.getMessage());
            return false;
        }
    }

    public void setFechaHora(String now) {
        fecha_hora = now;
    }
}
