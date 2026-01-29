package utn.frc.backend.api_pruebas.mapping;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "empleados")
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long legajo;

    private String nombre;
    private String apellido;
    private Long telefono_contacto;
    @OneToMany(mappedBy = "empleado")
    private List<Prueba> pruebas;

    public String toString(){
        return "empleado "+nombre + " " + apellido;
    }
}
