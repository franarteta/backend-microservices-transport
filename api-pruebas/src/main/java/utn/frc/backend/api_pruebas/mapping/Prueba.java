package utn.frc.backend.api_pruebas.mapping;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "pruebas")
public class Prueba {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="id_vehiculo")
    private Vehiculo vehiculo;

    @ManyToOne
    @JoinColumn(name="id_interesado")
    private Interesado interesado;

    @ManyToOne
    @JoinColumn(name="id_empleado")
    private Empleado empleado;

    private String fecha_hora_inicio;
    private String fecha_hora_fin;
    private String comentarios;
}
