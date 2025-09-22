package pe.com.busapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.com.busapi.entity.BusEntity;

public interface BusRepository extends JpaRepository<BusEntity, Long> {
}
