package utn.frc.backend.api_pruebas.mapping;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Entity
@Data
@Table(name="modelos")
public class Modelo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;

    @ManyToOne
    @JoinColumn(name="id_marca")
    private Marca marca;

    @OneToMany(mappedBy = "modelo")
    private List<Vehiculo> vehiculos;

    public String toString(){
        return "soyUnString";
    }

}
