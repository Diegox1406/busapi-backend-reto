package pe.com.busapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity(name = "MarcaEntity")
@Table(name = "marca")
public class MarcaEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "idmar")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre")
    private String nombre;
}
