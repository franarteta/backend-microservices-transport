package utn.frc.backend.api_pruebas.mapping;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name="vehiculos")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int patente;

    @ManyToOne
    @JoinColumn(name = "id_modelo")
    private Modelo modelo;

    @OneToMany(mappedBy = "vehiculo")
    private List<Posicion> posiciones;

    public String toString(){
        return "vehiculo";
    }



}
