package pe.com.busapi.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pe.com.busapi.dto.BusDTO;
import pe.com.busapi.entity.BusEntity;
import pe.com.busapi.mapper.BusMapper;
import pe.com.busapi.repository.BusRepository;
import pe.com.busapi.service.BusService;

@Service
public class BusServiceImpl implements BusService {

    private final BusRepository repository;
    private final BusMapper mapper;

    public BusServiceImpl(BusRepository repository, BusMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Page<BusDTO> findAll(Pageable pageable) {
        Page<BusEntity> busEntity = repository.findAll(pageable);
        return busEntity.map(mapper::toDTO);
    }

    @Override
    public BusDTO findById(Long id) {
        BusEntity busEntity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Bus con id " + id + " no encontrado"));
        return mapper.toDTO(busEntity);
    }
}
