package utn.frc.backend.api_pruebas.mapping;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "notificaciones_promocion")

public class NotificacionPromocion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String descripcion;

    private String fecha;

    @ManyToMany
    @JoinTable(
            name = "Notificaciones_Interesados",
            joinColumns = @JoinColumn(name = "notificacion_id"),
            inverseJoinColumns = @JoinColumn(name = "interesado_id"))
    private Set<Interesado> interesados = new HashSet<>();

    private Long interesadoId;

}
