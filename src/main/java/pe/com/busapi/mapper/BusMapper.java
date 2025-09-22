package pe.com.busapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.com.busapi.dto.BusDTO;
import pe.com.busapi.entity.BusEntity;

@Mapper(componentModel = "spring")
public interface BusMapper {
    @Mapping(source = "marca.nombre", target = "marca")
    BusDTO toDTO(BusEntity bus);
}
