package pe.com.busapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.com.busapi.entity.MarcaEntity;

public interface MarcaRepository extends JpaRepository<MarcaEntity, Long> {
}
