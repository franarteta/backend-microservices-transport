package utn.frc.backend.api_pruebas.mapping;


import jakarta.persistence.*;
import lombok.Data;


import java.util.List;

@Entity
@Data
@Table(name="marcas")
public class Marca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @OneToMany(mappedBy = "marca")
    private List<Modelo> modelos;

    public String  toString(){
        return"Marca{" +
                "nombre=" + nombre +'\'' + '}';
    }



}
