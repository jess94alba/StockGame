package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Refrigeracion;
import com.StockGame.StockGame.dtos.RefrigeracionDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface RefrigeracionMapper {
    RefrigeracionMapper INSTANCE = Mappers.getMapper(RefrigeracionMapper.class);

    RefrigeracionDto toDto(Refrigeracion refrigeracion);
    Refrigeracion toEntity(RefrigeracionDto refrigeracionDto);

    List<RefrigeracionDto> toDtoList(List<Refrigeracion> refrigeraciones);
    List<Refrigeracion> toEntityList(List<RefrigeracionDto> refrigeracionDtos);
}
