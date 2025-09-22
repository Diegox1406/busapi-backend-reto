package pe.com.busapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BusDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String numerobus;
    private String placa;
    private String caracteristicas;
    private String marca;
    private boolean activo;

}
