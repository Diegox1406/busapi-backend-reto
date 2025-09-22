package pe.com.busapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.OffsetDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity(name = "BusEntity")
@Table(name = "bus")
public class BusEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "idbus")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "numero_bus",length = 50, nullable = false, unique = true)
    private String numerobus;
    @Column(name = "placa", length = 10, nullable = false, unique = true)
    private String placa;
    @Column(name = "fecha_creacion", nullable = false)
    private final OffsetDateTime fechacreacion = OffsetDateTime.now();
    @Column(name = "caracteristicas", length = 300)
    private String caracteristicas;
    @ManyToOne
    @JoinColumn(name = "idmar", nullable = false)
    private MarcaEntity marca;
    @Column(name="activo", nullable = false)
    private boolean activo = true;
}
