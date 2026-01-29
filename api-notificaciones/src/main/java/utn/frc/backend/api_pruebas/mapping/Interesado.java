package utn.frc.backend.api_pruebas.mapping;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "interesados")
public class Interesado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo_documento;
    private String documento;
    private String nombre;
    private String apellido;
    private int restringido;
    private int nro_licencia;
    private String fecha_vencimiento_licencia;
    private String telefono;

    @OneToMany(mappedBy = "interesado")
    List<Prueba> pruebas;

    public String toString(){
        return "nombre" + nombre;
    }
}
