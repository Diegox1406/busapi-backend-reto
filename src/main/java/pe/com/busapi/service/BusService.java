package pe.com.busapi.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.com.busapi.dto.BusDTO;
import pe.com.busapi.entity.BusEntity;

import java.util.List;

public interface BusService {
    Page<BusDTO> findAll(Pageable pageable);
    BusDTO findById(Long id);
}
